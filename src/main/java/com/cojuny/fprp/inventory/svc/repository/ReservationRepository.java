package com.cojuny.fprp.inventory.svc.repository;

import com.cojuny.fprp.inventory.svc.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}