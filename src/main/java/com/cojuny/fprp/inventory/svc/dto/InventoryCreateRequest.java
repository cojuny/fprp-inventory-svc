package com.cojuny.fprp.inventory.svc.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InventoryCreateRequest {

    @NotBlank
    private String productId;

    @NotNull
    @Min(0)
    private Integer totalStock;

    public String getProductId() {
        return productId;
    }

    public Integer getTotalStock() {
        return totalStock;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setTotalStock(Integer totalStock) {
        this.totalStock = totalStock;
    }
}