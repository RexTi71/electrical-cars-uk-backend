package com.dominik.backend.repository;

import com.dominik.backend.model.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public interface ReservationsRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findAllByEmail(String email);
    @Query("""
            select r from Reservation r where r.charger.id = :charger_id
            and r.start < :end_time
            and r.end > :start_time
            """)
    List<Reservation> findAllByDate(@Param("charger_id") Long chargerId,
                                    @Param("start_time") OffsetDateTime startTime,
                                    @Param("end_time") OffsetDateTime endTime);
    @Query("""
            select count(r) > 0 from Reservation r where r.charger.id = :charger_id
            and r.start < :end_time
            and r.end > :start_time
            """)
    boolean existsOverlapping(@Param("charger_id") Long chargerId,
                                @Param("start_time") OffsetDateTime startTime,
                                @Param("end_time") OffsetDateTime endTime);
}
