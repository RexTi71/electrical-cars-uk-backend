package com.dominik.backend.reservations;

import com.dominik.backend.chargers.Charger;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "reservations")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;
    @Column(name = "start_time", nullable = false)
    private OffsetDateTime start;
    @Column(name = "end_time", nullable = false)
    private OffsetDateTime end;
    @Column(nullable = false)
    private String email;

}
