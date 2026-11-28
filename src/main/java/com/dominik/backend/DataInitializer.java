package com.dominik.backend;

import com.dominik.backend.model.entity.Charger;
import com.dominik.backend.model.entity.Reservation;
import com.dominik.backend.repository.ChargersRepository;
import com.dominik.backend.repository.ReservationsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    private final ChargersRepository chargersRepository;
    private final ReservationsRepository reservationsRepository;

    public DataInitializer(ChargersRepository chargersRepository,
                           ReservationsRepository reservationsRepository){
        this.chargersRepository = chargersRepository;
        this.reservationsRepository = reservationsRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!chargersRepository.findAll().isEmpty()) {
            return;
        }

        List<Charger> chargers = chargersRepository.saveAll(List.of(
                new Charger(null, "lnd", "London, X Street"),
                new Charger(null, "bgh", "Birmingham, Y Street"),
                new Charger(null, "dvr", "Dover, Z Street")
        ));

        Charger charger1 = chargers.get(0);
        Charger charger2 = chargers.get(1);
        Charger charger3 = chargers.get(2);

        OffsetDateTime now = OffsetDateTime.now();

        List<Reservation> reservations = List.of(
                new Reservation(null, charger1, now, now.plusHours(3), "john@example.com"),
                new Reservation(null, charger1, now.plusHours(3), now.plusHours(5), "anna@example.com"),
                new Reservation(null, charger1, now.plusHours(1), now.plusHours(2), "kate@example.com"),
                new Reservation(null, charger1, now.plusDays(1), now.plusDays(1).plusHours(2), "mark@example.com"),
                new Reservation(null, charger2, now, now.plusHours(3), "john@example.com"),
                new Reservation(null, charger2, now.plusHours(4), now.plusHours(6), "john@example.com"),
                new Reservation(null, charger3, now.plusDays(2), now.plusDays(2).plusHours(1), "john@example.com"),
                new Reservation(null, charger3, now.minusDays(1), now.minusDays(1).plusHours(2), "anna@example.com"),
                new Reservation(null, charger3, now.plusDays(2).plusHours(1), now.plusDays(2).plusHours(2), "kate@example.com")
        );

        reservationsRepository.saveAll(reservations);
    }
}
