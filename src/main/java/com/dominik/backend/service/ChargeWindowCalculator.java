package com.dominik.backend.service;

import com.dominik.backend.model.dto.ChargeWindow;
import com.dominik.backend.model.dto.CleanEnergyPeriod;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargeWindowCalculator {

    public ChargeWindow getBestChargeWindow(List<CleanEnergyPeriod> periods, int windowSize){

        double maxSum = -1.0;
        int from = 0;
        int to = windowSize - 1;
        double cleanEnergyPerc = 0.0;

        for (int i = 0; i <= periods.size() - windowSize; i++) {
            int end = i + windowSize - 1;
            double sum = calculateWindowSum(periods, from, to);
            if (sum > maxSum) {
                maxSum = sum;
                from = i;
                to = end;
                cleanEnergyPerc = sum / windowSize;
            }
        }

        return new ChargeWindow(from, to, cleanEnergyPerc);
    }
    private double calculateWindowSum(List<CleanEnergyPeriod> periods, int from, int to){
        double sum = 0.0;

        for (int i = from; i <= to; i++) {
            sum += periods.get(i).cleanEnergyShare();
        }
        return sum;
    }
}
