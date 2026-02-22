package com.cojuny.fprp.inventory.svc.controller;

import com.cojuny.fprp.inventory.svc.dto.ReservationCreateRequest;
import com.cojuny.fprp.inventory.svc.dto.ReservationResponse;
import com.cojuny.fprp.inventory.svc.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    /**
     * POST /reservations
     */
    @PostMapping
    public ResponseEntity<ReservationResponse> reserve(@Valid @RequestBody ReservationCreateRequest req) {
        return ResponseEntity.ok(service.reserve(req.getOrderId(), req.getProductId(), req.getQuantity()));
    }

    /**
     * POST /reservations/{id}/confirm
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<ReservationResponse> confirm(@PathVariable Long id) {
        return ResponseEntity.ok(service.confirm(id));
    }

    /**
     * POST /reservations/{id}/cancel
     */
    @PostMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancel(id));
    }
}