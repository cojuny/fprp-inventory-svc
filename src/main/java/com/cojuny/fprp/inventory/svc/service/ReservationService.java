package com.cojuny.fprp.inventory.svc.service;

import com.cojuny.fprp.inventory.svc.dto.ReservationResponse;
import com.cojuny.fprp.inventory.svc.entity.Inventory;
import com.cojuny.fprp.inventory.svc.entity.Reservation;
import com.cojuny.fprp.inventory.svc.exception.InsufficientStockException;
import com.cojuny.fprp.inventory.svc.exception.NotFoundException;
import com.cojuny.fprp.inventory.svc.repository.InventoryRepository;
import com.cojuny.fprp.inventory.svc.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservationService {

    private final InventoryRepository inventoryRepository;
    private final ReservationRepository reservationRepository;

    public ReservationService(InventoryRepository inventoryRepository, ReservationRepository reservationRepository) {
        this.inventoryRepository = inventoryRepository;
        this.reservationRepository = reservationRepository;
    }

    @Transactional
    public ReservationResponse reserve(Long orderId, String productId, int quantity) {
        Inventory inv = inventoryRepository.findByProductIdForUpdate(productId)
                .orElseThrow(() -> new NotFoundException("Inventory not found for productId=" + productId));

        if (inv.getAvailableStock() < quantity) {
            throw new InsufficientStockException(
                    "Insufficient stock for productId=" + productId +
                            ", required=" + quantity +
                            ", available=" + inv.getAvailableStock()
            );
        }

        inv.reserve(quantity);
        inventoryRepository.save(inv);

        Reservation reservation = new Reservation(orderId, productId, quantity);
        reservationRepository.save(reservation);

        return new ReservationResponse(
                reservation.getId(),
                reservation.getOrderId(),
                reservation.getProductId(),
                reservation.getQuantity(),
                reservation.getStatus(),
                reservation.getCreatedAt()
        );
    }

    @Transactional
    public ReservationResponse confirm(Long reservationId) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new NotFoundException("Reservation not found id=" + reservationId));

        if (!"RESERVED".equals(r.getStatus().name())) {
            // idempotency-ish: return current state
            return toResponse(r);
        }

        Inventory inv = inventoryRepository.findByProductIdForUpdate(r.getProductId())
                .orElseThrow(() -> new NotFoundException("Inventory not found for productId=" + r.getProductId()));

        // confirm = deduct total + release reserved
        inv.decrease(r.getQuantity());
        inv.release(r.getQuantity());
        inventoryRepository.save(inv);

        r.confirm();
        reservationRepository.save(r);

        return toResponse(r);
    }

    @Transactional
    public ReservationResponse cancel(Long reservationId) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new NotFoundException("Reservation not found id=" + reservationId));

        if (!"RESERVED".equals(r.getStatus().name())) {
            return toResponse(r);
        }

        Inventory inv = inventoryRepository.findByProductIdForUpdate(r.getProductId())
                .orElseThrow(() -> new NotFoundException("Inventory not found for productId=" + r.getProductId()));

        inv.release(r.getQuantity());
        inventoryRepository.save(inv);

        r.cancel();
        reservationRepository.save(r);

        return toResponse(r);
    }

    private ReservationResponse toResponse(Reservation r) {
        return new ReservationResponse(
                r.getId(),
                r.getOrderId(),
                r.getProductId(),
                r.getQuantity(),
                r.getStatus(),
                r.getCreatedAt()
        );
    }
}