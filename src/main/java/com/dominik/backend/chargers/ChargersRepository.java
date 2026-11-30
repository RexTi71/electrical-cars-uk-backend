package com.dominik.backend.chargers;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargersRepository extends JpaRepository<Charger, Long> {
}
