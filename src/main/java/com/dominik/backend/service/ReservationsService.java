package com.dominik.backend.service;

import com.dominik.backend.exception.ReservationOverlappingException;
import com.dominik.backend.model.dto.ReservationRequest;
import com.dominik.backend.model.dto.ReservationResponse;
import com.dominik.backend.model.entity.Reservation;
import com.dominik.backend.repository.ReservationsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservationsService {
    private final ReservationsRepository repository;
    private final ChargersService chargersService;

    public ReservationsService(ReservationsRepository repository,
                               ChargersService chargersService){
        this.repository = repository;
        this.chargersService = chargersService;
    }

    public List<ReservationResponse> getReservationsForEmail(String email){
        return repository.findAllByEmail(email).stream()
                .map(reservation -> new ReservationResponse(chargersService
                        .getChargerById(reservation.getCharger().getId())
                        .getName(),
                        reservation.getStart(),
                        reservation.getEnd())).toList();
    }

    @Transactional
    public String addReservation(ReservationRequest request){
        Reservation reservation = ReservationRequest.from(request);
        reservation.setCharger(chargersService.getChargerById(request.chargerId()));

        if(repository.existsOverlapping(
                reservation.getCharger().getId(),
                reservation.getStart(),
                reservation.getEnd())){
            throw new ReservationOverlappingException("Charger is already reserved for this time.");
        }

        repository.saveAndFlush(reservation);
        return "Created a reservation";
    }
}
