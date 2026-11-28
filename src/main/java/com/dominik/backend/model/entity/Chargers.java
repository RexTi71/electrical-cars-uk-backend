package com.dominik.backend.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chargers")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Chargers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 3)
    private String name;
    @Column(nullable = false)
    private String localization;
}
