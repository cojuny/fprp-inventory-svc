package com.cojuny.fprp.inventory.svc.service;

import com.cojuny.fprp.inventory.svc.dto.InventoryResponse;
import com.cojuny.fprp.inventory.svc.entity.Inventory;
import com.cojuny.fprp.inventory.svc.exception.NotFoundException;
import com.cojuny.fprp.inventory.svc.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional(readOnly = true)
    public InventoryResponse get(String productId) {
        Inventory inv = inventoryRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Inventory not found for productId=" + productId));

        return new InventoryResponse(inv.getProductId(), inv.getTotalStock(), inv.getReservedStock(), inv.getAvailableStock());
    }

    @Transactional
    public InventoryResponse createOrSet(String productId, int totalStock) {
        Inventory inv = inventoryRepository.findById(productId)
                .orElseGet(() -> new Inventory(productId, 0));

        inv.setTotalStock(totalStock);
        inventoryRepository.save(inv);

        return new InventoryResponse(inv.getProductId(), inv.getTotalStock(), inv.getReservedStock(), inv.getAvailableStock());
    }

    @Transactional
    public InventoryResponse increase(String productId, int qty) {
        Inventory inv = inventoryRepository.findByProductIdForUpdate(productId)
                .orElseThrow(() -> new NotFoundException("Inventory not found for productId=" + productId));

        inv.increase(qty);
        inventoryRepository.save(inv);

        return new InventoryResponse(inv.getProductId(), inv.getTotalStock(), inv.getReservedStock(), inv.getAvailableStock());
    }

    @Transactional
    public InventoryResponse decrease(String productId, int qty) {
        Inventory inv = inventoryRepository.findByProductIdForUpdate(productId)
                .orElseThrow(() -> new NotFoundException("Inventory not found for productId=" + productId));

        inv.decrease(qty);
        inventoryRepository.save(inv);

        return new InventoryResponse(inv.getProductId(), inv.getTotalStock(), inv.getReservedStock(), inv.getAvailableStock());
    }
}