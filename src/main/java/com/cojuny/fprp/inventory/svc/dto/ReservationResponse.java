package com.cojuny.fprp.inventory.svc.dto;

import com.cojuny.fprp.inventory.svc.entity.ReservationStatus;

import java.time.LocalDateTime;

public class ReservationResponse {

    private Long id;
    private Long orderId;
    private String productId;
    private int quantity;
    private ReservationStatus status;
    private LocalDateTime createdAt;

    public ReservationResponse(Long id, Long orderId, String productId, int quantity,
                               ReservationStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}