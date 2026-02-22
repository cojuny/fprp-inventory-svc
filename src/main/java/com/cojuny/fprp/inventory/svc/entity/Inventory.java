package com.cojuny.fprp.inventory.svc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @Column(name = "product_id", length = 50, nullable = false)
    private String productId;

    @Column(name = "total_stock", nullable = false)
    private int totalStock;

    @Column(name = "reserved_stock", nullable = false)
    private int reservedStock;

    @Column(name = "updated_at")
    private Instant updatedAt;

    protected Inventory() {
        // JPA
    }

    public Inventory(String productId, int totalStock) {
        this.productId = productId;
        this.totalStock = totalStock;
        this.reservedStock = 0;
    }

    public String getProductId() {
        return productId;
    }

    public int getTotalStock() {
        return totalStock;
    }

    public int getReservedStock() {
        return reservedStock;
    }

    public int getAvailableStock() {
        return totalStock - reservedStock;
    }

    public void setTotalStock(int totalStock) {
        this.totalStock = totalStock;
    }

    public void increase(int qty) {
        this.totalStock += qty;
    }

    public void decrease(int qty) {
        this.totalStock -= qty;
    }

    public void reserve(int qty) {
        this.reservedStock += qty;
    }

    public void release(int qty) {
        this.reservedStock -= qty;
    }
}