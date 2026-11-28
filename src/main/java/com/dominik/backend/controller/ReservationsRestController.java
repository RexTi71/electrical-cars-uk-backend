package com.dominik.backend.controller;
import com.dominik.backend.model.dto.ReservationRequest;
import com.dominik.backend.model.dto.ReservationResponse;
import com.dominik.backend.service.ReservationsService;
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
    public ResponseEntity<List<ReservationResponse>> getReservationsForEmail(@RequestParam(name = "email") String email){
        return ResponseEntity.ok(service.getReservationsForEmail(email));
    }
    @PostMapping
    public ResponseEntity<String> addReservation(@RequestBody ReservationRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addReservation(request));
    }
}
