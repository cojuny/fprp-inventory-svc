package com.cojuny.fprp.inventory.svc.dto;

public class InventoryResponse {

    private String productId;
    private int totalStock;
    private int reservedStock;
    private int availableStock;

    public InventoryResponse(String productId, int totalStock, int reservedStock, int availableStock) {
        this.productId = productId;
        this.totalStock = totalStock;
        this.reservedStock = reservedStock;
        this.availableStock = availableStock;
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
        return availableStock;
    }
}