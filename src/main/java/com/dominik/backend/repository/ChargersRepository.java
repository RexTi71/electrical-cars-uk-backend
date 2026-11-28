package com.dominik.backend.repository;

import com.dominik.backend.model.entity.Chargers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargersRepository extends JpaRepository<Chargers, Long> {
}
