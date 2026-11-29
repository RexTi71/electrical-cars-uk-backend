package com.dominik.backend.service;

import com.dominik.backend.exception.ReservationCancelException;
import com.dominik.backend.exception.ReservationOverlappingException;
import com.dominik.backend.model.dto.ReservationDetailedResponse;
import com.dominik.backend.model.dto.ReservationRequest;
import com.dominik.backend.model.dto.ReservationResponse;
import com.dominik.backend.model.entity.Reservation;
import com.dominik.backend.repository.ReservationsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ReservationsService {
    private final ReservationsRepository repository;
    private final ChargersService chargersService;

    public ReservationsService(ReservationsRepository repository,
                               ChargersService chargersService){
        this.repository = repository;
        this.chargersService = chargersService;
    }

    public List<ReservationResponse> getReservationsForChargerId(Long chargerId, OffsetDateTime startDate){
        final int hours_window = 24 + 6;
        return repository.findAllByDate(chargerId, startDate, startDate.plusHours(hours_window)).stream()
                .map(ReservationResponse::from)
                .toList();
    }

    public List<ReservationDetailedResponse> getReservationsForEmail(String email){
        return repository.findAllByEmailAndStartAfter(email, OffsetDateTime.now()).stream()
                .map(reservation -> new ReservationDetailedResponse(
                        reservation.getId(),
                        reservation.getCharger().getName(),
                        reservation.getCharger().getLocalization(),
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

    @Transactional
    public void cancelReservationWithId(Long id){
        Reservation reservationForCancel = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("There is no reservation with given id."));

        if(reservationForCancel.getStart().isBefore(OffsetDateTime.now())){
            throw new ReservationCancelException("Only reservations that have not started yet can be cancelled.");
        }

        repository.deleteById(id);
    }

}
