package com.dominik.backend.controller;
import com.dominik.backend.model.dto.ReservationRequest;
import com.dominik.backend.model.dto.ReservationResponse;
import com.dominik.backend.service.ReservationsService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationsRestController {
    private final ReservationsService service;

    public ReservationsRestController(ReservationsService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponse>> getReservationsForEmail(
            @RequestParam(name = "email")
            @NotBlank(message = "Email is required.")
            @Email(message = "Provided email was not valid.") String email){
        return ResponseEntity.ok(service.getReservationsForEmail(email));
    }

    @PostMapping
    public ResponseEntity<String> addReservation(@Valid @RequestBody ReservationRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addReservation(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelReservationWithId(@PathVariable("id") Long id){
        service.cancelReservationWithId(id);
        return ResponseEntity.noContent().build();
    }
}
