package com.dominik.backend.service;

import com.dominik.backend.model.dto.EnergyMixResponse;
import com.dominik.backend.model.dto.FuelShare;
import com.dominik.backend.model.dto.GenerationPeriod;
import com.dominik.backend.model.dto.GenerationResponse;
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

    private static final Set<String> CLEAN_FUELS = Set.of(
            "biomass", "nuclear", "hydro", "wind","solar"
    );

    public EnergyMixService(ObjectMapper objectMapper){
        this.objectMapper = objectMapper;
    }

    public List<EnergyMixResponse>  getEnergyMixForThreeDays(){
        LocalDate dateToday = LocalDate.now();
        List<EnergyMixResponse> responses = new ArrayList<>();
        for(int i = 0; i < 3; i++){
            LocalDate date = dateToday.plusDays(i);
            responses.add(calculateAverageOfEachFuel(date));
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

    private EnergyMixResponse  calculateAverageOfEachFuel(LocalDate date){
        List<GenerationPeriod> apiResponse = loadJsonResponse().data();

        ZoneId ukZone = ZoneId.of("Europe/London");
        List<List<FuelShare>> fuelShares = new ArrayList<>();
        for(var mix: apiResponse){
            LocalDate localDate = OffsetDateTime.parse(mix.from().toString())
                    .atZoneSameInstant(ukZone)
                    .toLocalDate();
            if(localDate.equals(date)){
                fuelShares.add(mix.generationMix());
            }
        }

        Map<String, Double> fuelAvg = fuelShares.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.groupingBy(
                        FuelShare::fuel,
                        Collectors.averagingDouble(FuelShare::perc)
                ));
        fuelAvg.replaceAll((fuel, avg) -> Math.round(avg * 100.0) / 100.0);
        List<FuelShare> fuels = new ArrayList<>();
        for(var entry : fuelAvg.entrySet()){
            fuels.add(new FuelShare(entry.getKey(),entry.getValue()));
        }
        double cleanEnergyShare = fuelAvg.entrySet().stream()
                .filter(entry -> isClean(entry.getKey()))
                .mapToDouble(Map.Entry::getValue)
                .sum();
        cleanEnergyShare = Math.round(cleanEnergyShare * 100.0) / 100.0;
        return new EnergyMixResponse(date, fuels, cleanEnergyShare);
    }
    private boolean isClean(String fuelName){
        return fuelName != null && CLEAN_FUELS.contains(fuelName.toLowerCase());
    }
}
