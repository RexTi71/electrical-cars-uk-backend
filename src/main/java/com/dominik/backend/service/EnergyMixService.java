package com.dominik.backend.service;

import com.dominik.backend.model.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.*;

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
    public ChargeWindowResponse getChargeWindowForDuration(short hours){
        LocalDate forecastStartDate = LocalDate.now(ukZone).plusDays(1);

       GenerationResponse apiResponse =  restClient
               .getGenerationMix(forecastStartDate, forecastStartDate.plusDays(2));

       List<CleanEnergyPeriod> cleanEnergyPeriods = apiResponse.data().stream()
               .map(period -> new CleanEnergyPeriod(period.from(),
                       period.to(),
                       calculator.calculateCleanEnergyShare(period.generationMix()))).toList();
        //Times 2 because intervals are by 30 mins
        //So in 6 hours there will be 12 intervals
        ChargeWindow chargeWindow = calculator.slidingWindowAlgorithm(cleanEnergyPeriods, hours * 2);

        return new ChargeWindowResponse(
               cleanEnergyPeriods.get(chargeWindow.from()).from(),
               cleanEnergyPeriods.get(chargeWindow.to()).to(),
               chargeWindow.cleanEnergyShare()
       );
    }


}
