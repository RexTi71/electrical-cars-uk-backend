package com.dominik.backend.controller;
import com.dominik.backend.model.dto.ReservationDetailedResponse;
import com.dominik.backend.model.dto.ReservationRequest;
import com.dominik.backend.model.dto.ReservationResponse;
import com.dominik.backend.service.ReservationsService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "${frontend.url}")
@RequestMapping("/api/reservations")
public class ReservationsRestController {
    private final ReservationsService service;

    public ReservationsRestController(ReservationsService service){
        this.service = service;
    }

    @GetMapping("/{chargerId}")
    public ResponseEntity<List<ReservationResponse>> getReservationsForChargerId(@PathVariable("chargerId") Long chargerId,
                                                                            @RequestParam("date") OffsetDateTime startDate){
        return ResponseEntity.ok(service.getReservationsForChargerId(chargerId, startDate));
    }
    @GetMapping
    public ResponseEntity<List<ReservationDetailedResponse>> getReservationsForEmail(
            @RequestParam(name = "email")
            @NotBlank(message = "Email is required.")
            @Email(message = "Provided email was not valid.") String email){
        return ResponseEntity.ok(service.getReservationsForEmail(email));
    }

    @PostMapping
    public ResponseEntity<Map<String,String>> addReservation(@Valid @RequestBody ReservationRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("response", service.addReservation(request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelReservationWithId(@PathVariable("id") Long id){
        service.cancelReservationWithId(id);
        return ResponseEntity.noContent().build();
    }
}
