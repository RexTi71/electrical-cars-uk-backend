package com.dominik.backend.service;

import com.dominik.backend.model.dto.EnergyMixResponse;
import com.dominik.backend.model.dto.FuelShare;
import com.dominik.backend.model.dto.GenerationPeriod;
import com.dominik.backend.model.dto.GenerationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EnergyMixService {
    private final NESORestClient restClient;
    private final EnergyMixCalculator calculator;
    @Value("${timezone}")
    private ZoneId ukZone;

    public EnergyMixService(NESORestClient restClient,
                            EnergyMixCalculator calculator){
        this.restClient = restClient;
        this.calculator = calculator;
    }

    public List<EnergyMixResponse> getEnergyMixForThreeDays(){
        LocalDate dateToday = LocalDate.now(ukZone);
        List<EnergyMixResponse> responses = new ArrayList<>();
        GenerationResponse apiResponse = restClient.getGenerationMixTo(dateToday.plusDays(3));

        if(apiResponse.data() == null)
        {
            throw new IllegalStateException("Failed to read data from api");
        }

        for(int i = 0; i < 3; i++){
            LocalDate date = dateToday.plusDays(i);
            responses.add(calculator.calculateDailyEnergyMix(date, apiResponse.data()));
        }
        return responses;

    }


}
