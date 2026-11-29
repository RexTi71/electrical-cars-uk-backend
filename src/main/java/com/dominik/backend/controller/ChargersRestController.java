package com.dominik.backend.controller;

import com.dominik.backend.model.dto.ChargerResponse;
import com.dominik.backend.service.ChargersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "${frontend.url}")
@RequestMapping("/api/chargers")
public class ChargersRestController {
    private final ChargersService service;

    public ChargersRestController(ChargersService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ChargerResponse>> getAllChargers(){
        return ResponseEntity.ok(service.getAllChargers());
    }
}
