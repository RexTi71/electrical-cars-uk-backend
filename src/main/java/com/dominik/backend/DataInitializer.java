package com.dominik.backend;

import com.dominik.backend.chargers.Charger;
import com.dominik.backend.reservations.Reservation;
import com.dominik.backend.chargers.ChargersRepository;
import com.dominik.backend.reservations.ReservationsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    private final ChargersRepository chargersRepository;

    public DataInitializer(ChargersRepository chargersRepository){
        this.chargersRepository = chargersRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!chargersRepository.findAll().isEmpty()) {
            return;
        }

        chargersRepository.saveAll(List.of(
                new Charger(null, "LND", "London, X Street"),
                new Charger(null, "BGH", "Birmingham, Y Street"),
                new Charger(null, "DVR", "Dover, Z Street")
        ));

    }
}
