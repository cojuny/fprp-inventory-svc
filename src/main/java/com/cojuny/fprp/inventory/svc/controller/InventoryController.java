package com.cojuny.fprp.inventory.svc.controller;

import com.cojuny.fprp.inventory.svc.dto.InventoryAdjustRequest;
import com.cojuny.fprp.inventory.svc.dto.InventoryCreateRequest;
import com.cojuny.fprp.inventory.svc.dto.InventoryResponse;
import com.cojuny.fprp.inventory.svc.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    /**
     * GET /inventory/{productId}
     */
    @GetMapping("/{productId}")
    public ResponseEntity<InventoryResponse> get(@PathVariable String productId) {
        return ResponseEntity.ok(service.get(productId));
    }

    /**
     * POST /inventory
     */
    @PostMapping
    public ResponseEntity<InventoryResponse> createOrSet(@Valid @RequestBody InventoryCreateRequest req) {
        return ResponseEntity.ok(service.createOrSet(req.getProductId(), req.getTotalStock()));
    }

    /**
     * POST /inventory/{productId}/increase
     */
    @PostMapping("/{productId}/increase")
    public ResponseEntity<InventoryResponse> increase(
            @PathVariable String productId,
            @Valid @RequestBody InventoryAdjustRequest req) {

        return ResponseEntity.ok(service.increase(productId, req.getQuantity()));
    }

    /**
     * POST /inventory/{productId}/decrease
     */
    @PostMapping("/{productId}/decrease")
    public ResponseEntity<InventoryResponse> decrease(
            @PathVariable String productId,
            @Valid @RequestBody InventoryAdjustRequest req) {

        return ResponseEntity.ok(service.decrease(productId, req.getQuantity()));
    }
}