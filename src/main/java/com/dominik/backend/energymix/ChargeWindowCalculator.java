package com.dominik.backend.energymix;

import com.dominik.backend.energymix.dto.ChargeWindow;
import com.dominik.backend.energymix.dto.CleanEnergyPeriod;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Finds the optimal charging window based on clean energy share.
 */
@Service
public class ChargeWindowCalculator {

    /**
     * Finds the continuous window of {@code windowSize} intervals with the highest average clean energy share.
     * Assumes {@code periods} is sorted chronologically and has at least {@code windowSize} elements.
     */
    public ChargeWindow getBestChargeWindow(List<CleanEnergyPeriod> periods, int windowSize){

        double maxSum = -1.0;
        int from = 0;
        int to = windowSize - 1;
        double cleanEnergyPerc = 0.0;

        for (int i = 0; i <= periods.size() - windowSize; i++) {
            int end = i + windowSize - 1;
            double sum = calculateWindowSum(periods, i, end);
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
