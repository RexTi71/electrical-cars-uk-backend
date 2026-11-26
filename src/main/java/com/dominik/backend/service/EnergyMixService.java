package com.dominik.backend.service;

import com.dominik.backend.model.dto.EnergyMixResponse;
import com.dominik.backend.model.dto.FuelShare;
import com.dominik.backend.model.dto.GenerationPeriod;
import com.dominik.backend.model.dto.GenerationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EnergyMixService {
    private final ObjectMapper objectMapper;
    private final NESORestClient restClient;

    private static final Set<String> CLEAN_FUELS = Set.of(
            "biomass", "nuclear", "hydro", "wind","solar"
    );
    @Value("${timezone}")
    private ZoneId ukZone;

    public EnergyMixService(ObjectMapper objectMapper,
                            NESORestClient restClient){
        this.objectMapper = objectMapper;
        this.restClient = restClient;
    }

    public List<EnergyMixResponse> getEnergyMixForThreeDays(){
        LocalDate dateToday = LocalDate.now(ukZone);
        List<EnergyMixResponse> responses = new ArrayList<>();

        for(int i = 0; i < 3; i++){
            LocalDate date = dateToday.plusDays(i);
            responses.add(calculateDailyEnergyMix(date));
        }
        return responses;

    }
    //Temporary function for testing
    private GenerationResponse loadJsonResponse(){
        try (InputStream in = new ClassPathResource("example.json").getInputStream())
        {
            return objectMapper.readValue(in, GenerationResponse.class);
        }catch (IOException ex){
            return null;
        }
    }

    private EnergyMixResponse  calculateDailyEnergyMix(LocalDate date){
        List<GenerationPeriod> apiData = loadJsonResponse().data();

        List<FuelShare> fuelShares = getAllFuelShare(apiData, date);

        List<FuelShare> fuels = calculateAverageOfEachFuel(fuelShares);

        double cleanEnergyShare = calculateCleanEnergyShare(fuels);
        cleanEnergyShare = Math.round(cleanEnergyShare * 100.0) / 100.0;

        return new EnergyMixResponse(date, fuels, cleanEnergyShare);
    }
    private List<FuelShare> getAllFuelShare(List<GenerationPeriod> apiData,
                                            LocalDate date){
        List<FuelShare> fuelShares = new ArrayList<>();
        for(var mix: apiData){
            LocalDate localDate = OffsetDateTime.parse(mix.from().toString())
                    .atZoneSameInstant(ukZone)
                    .toLocalDate();
            if(localDate.equals(date)){
                fuelShares.addAll(mix.generationMix());
            }
        }
        return fuelShares;
    }
    private List<FuelShare> calculateAverageOfEachFuel(List<FuelShare> fuelShares){
        Map<String, Double> fuelAvg = fuelShares.stream()
                .collect(Collectors.groupingBy(
                        FuelShare::fuel,
                        Collectors.averagingDouble(FuelShare::perc)
                ));

        fuelAvg.replaceAll((fuel, avg) -> Math.round(avg * 100.0) / 100.0);

        return fuelAvg.entrySet().stream()
                .map(entry -> new FuelShare(entry.getKey(),entry.getValue()))
                .toList();
    }
    private double calculateCleanEnergyShare(List<FuelShare> fuelShares){
        return fuelShares.stream()
                .filter(fuelShare -> isClean(fuelShare.fuel()))
                .mapToDouble(FuelShare::perc)
                .sum();
    }
    private boolean isClean(String fuelName){
        return fuelName != null && CLEAN_FUELS.contains(fuelName.toLowerCase());
    }
}
