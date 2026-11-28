package com.dominik.backend.repository;

import com.dominik.backend.model.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationsRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findAllByEmail(String email);
}
