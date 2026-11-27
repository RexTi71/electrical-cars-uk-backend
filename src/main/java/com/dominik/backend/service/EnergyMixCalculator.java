package com.dominik.backend.service;

import com.dominik.backend.model.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EnergyMixCalculator {
    private static final Set<String> CLEAN_FUELS = Set.of(
            "biomass", "nuclear", "hydro", "wind", "solar");
    @Value("${timezone}")
    private ZoneId ukZone;

    public EnergyMixResponse calculateDailyEnergyMix(LocalDate date,
                                                      List<GenerationPeriod> apiData){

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

    public double calculateCleanEnergyShare(List<FuelShare> fuelShares){
        return fuelShares.stream()
                .filter(fuelShare -> isClean(fuelShare.fuel()))
                .mapToDouble(FuelShare::perc)
                .sum();
    }
    public ChargeWindow slidingWindowAlgorithm(List<CleanEnergyPeriod> periods, int windowSize){
        double maxSum = -1.0;
        int from = 0;
        int to = windowSize - 1;
        double cleanEnergyPerc = 0.0;

        for (int i = 0; i <= periods.size() - windowSize; i++) {
            double sum = 0.0;
            int end = i + windowSize - 1;

            for (int j = i; j <= end; j++) {
                sum += periods.get(j).cleanEnergyShare();
            }

            if (sum > maxSum) {
                maxSum = sum;
                from = i;
                to = end;
                cleanEnergyPerc = sum / windowSize;
            }
        }

        return new ChargeWindow(from, to, cleanEnergyPerc);
    }
    private boolean isClean(String fuelName){
        return fuelName != null && CLEAN_FUELS.contains(fuelName.toLowerCase());
    }
}
