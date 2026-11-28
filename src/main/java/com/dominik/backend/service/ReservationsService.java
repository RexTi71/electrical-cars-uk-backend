package com.dominik.backend.service;

import com.dominik.backend.model.dto.ReservationRequest;
import com.dominik.backend.model.dto.ReservationResponse;
import com.dominik.backend.model.entity.Reservation;
import com.dominik.backend.repository.ReservationsRepository;
import org.springframework.stereotype.Service;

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
    public String addReservation(ReservationRequest request){
        Reservation reservation = ReservationRequest.from(request);
        reservation.setCharger(chargersService.getChargerById(request.chargerId()));

        repository.saveAndFlush(reservation);
        return "Created a reservation";
    }
}
