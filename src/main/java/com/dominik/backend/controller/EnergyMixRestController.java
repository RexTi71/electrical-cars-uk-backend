package com.dominik.backend.controller;

import com.dominik.backend.model.dto.ChargeWindowResponse;
import com.dominik.backend.model.dto.EnergyMixResponse;

import com.dominik.backend.service.EnergyMixService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/energy")
public class EnergyMixRestController {
    private final EnergyMixService service;

    public EnergyMixRestController(EnergyMixService service){
        this.service = service;
    }

    @GetMapping("/mix")
    public ResponseEntity<List<EnergyMixResponse>> getEnergyMixForThreeDays(){
        return ResponseEntity.ok(service.getEnergyMixForThreeDays());
    }

    @GetMapping("/charge-window")
    public ResponseEntity<ChargeWindowResponse> getChargeWindowForDuration(
            @RequestParam("duration")
            @Min(value = 1, message = "Hours must be higher or equal to 1")
            @Max(value = 6, message = "Hours must be lower or equal to 6") short hours){
        return ResponseEntity.ok(service.getChargeWindowForDuration(hours));
    }
}
