package com.dominik.backend.reservations;

import com.dominik.backend.chargers.Charger;
import com.dominik.backend.chargers.ChargersService;
import com.dominik.backend.reservations.dto.ReservationRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationsServiceTest {
    @Mock
    private ReservationsRepository repository;

    @Mock
    private ChargersService chargersService;

    @InjectMocks
    private ReservationsService service;

    @Test
    void addReservation_OverlappingExists_ThrowsExceptionAndDoesNotSave() {

        OffsetDateTime start = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, ZoneOffset.UTC);
        OffsetDateTime end = start.plusHours(2);
        ReservationRequest request = new ReservationRequest(1L, start, end, "user@example.com");

        Charger charger = new Charger();
        charger.setId(1L);

        when(chargersService.getChargerById(1L)).thenReturn(charger);
        when(repository.existsOverlapping(1L, start, end)).thenReturn(true);


        assertThatThrownBy(() -> service.addReservation(request))
                .isInstanceOf(ReservationOverlappingException.class)
                .hasMessage("Charger is already reserved for this time.");

        verify(repository, never()).saveAndFlush(any());
    }

    @Test
    void addReservation_ValidRequest_SavesReservationAndReturnsConfirmation() {
        // given
        OffsetDateTime start = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, ZoneOffset.UTC);
        OffsetDateTime end = start.plusHours(3);
        ReservationRequest request = new ReservationRequest(1L, start, end, "user@example.com");

        Charger charger = new Charger();
        charger.setId(1L);

        when(chargersService.getChargerById(1L)).thenReturn(charger);
        when(repository.existsOverlapping(1L, start, end)).thenReturn(false);

        String result = service.addReservation(request);

        assertThat(result).isEqualTo("Created a reservation");

        ArgumentCaptor<Reservation> captor = ArgumentCaptor.forClass(Reservation.class);
        verify(repository).saveAndFlush(captor.capture());

        Reservation saved = captor.getValue();
        assertThat(saved.getCharger()).isSameAs(charger);
        assertThat(saved.getStart()).isEqualTo(start);
        assertThat(saved.getEnd()).isEqualTo(end);
        assertThat(saved.getEmail()).isEqualTo("user@example.com");
    }
    @Test
    void cancelReservationWithId_ReservationDoesNotExist_ThrowsNoSuchElementException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.cancelReservationWithId(99L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessage("There is no reservation with given id.");

        verify(repository, never()).deleteById(any());
    }
    @Test
    void cancelReservationWithId_ReservationAlreadyStarted_ThrowsReservationCancelException() {
        Reservation pastReservation = new Reservation(
                10L,
                new Charger(),
                OffsetDateTime.now().minusMinutes(15),
                OffsetDateTime.now().plusHours(1),
                "user@example.com"
        );
        when(repository.findById(10L)).thenReturn(Optional.of(pastReservation));

        assertThatThrownBy(() -> service.cancelReservationWithId(10L))
                .isInstanceOf(ReservationCancelException.class)
                .hasMessage("Only reservations that have not started yet can be cancelled.");

        verify(repository, never()).deleteById(any());
    }

    @Test
    void cancelReservationWithId_ReservationInFuture_DeletesReservation() {
        Reservation futureReservation = new Reservation(
                10L,
                new Charger(),
                OffsetDateTime.now().plusHours(2),
                OffsetDateTime.now().plusHours(4),
                "user@example.com"
        );
        when(repository.findById(10L)).thenReturn(Optional.of(futureReservation));

        service.cancelReservationWithId(10L);

        verify(repository).deleteById(10L);
    }

}