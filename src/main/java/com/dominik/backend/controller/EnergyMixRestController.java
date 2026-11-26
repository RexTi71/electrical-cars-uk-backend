package com.dominik.backend.controller;

import com.dominik.backend.model.dto.EnergyMixResponse;
import com.dominik.backend.model.dto.FuelShare;
import com.dominik.backend.model.dto.GenerationResponse;
import com.dominik.backend.service.EnergyMixService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/energy-mix")
public class EnergyMixRestController {
    private final EnergyMixService service;

    public EnergyMixRestController(EnergyMixService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EnergyMixResponse>> getEnergyMixForThreeDays(){
        return ResponseEntity.ok(service.getEnergyMixForThreeDays());
    }
}
