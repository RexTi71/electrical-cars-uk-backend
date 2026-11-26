package com.dominik.backend.controller;

import com.dominik.backend.model.dto.EnergyMixResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/energy-mix")
public class EnergyMixRestController {
    @GetMapping
    public ResponseEntity<List<EnergyMixResponse>> getEnergyMixForThreeDays(){
        return null;
    }
}
