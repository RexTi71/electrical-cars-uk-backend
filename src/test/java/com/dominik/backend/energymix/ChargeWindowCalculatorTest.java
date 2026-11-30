package com.dominik.backend.energymix;

import com.dominik.backend.energymix.dto.ChargeWindow;
import com.dominik.backend.energymix.dto.CleanEnergyPeriod;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ChargeWindowCalculatorTest {
    ChargeWindowCalculator calculator;
    @BeforeEach
    public void setUp(){
        calculator = new ChargeWindowCalculator();
    }
    private List<CleanEnergyPeriod> periods(double... shares) {
        return periodsFrom(OffsetDateTime.of(2026, 12, 1, 0, 0, 0, 0, ZoneOffset.UTC), shares);
    }

    private List<CleanEnergyPeriod> periodsFrom(OffsetDateTime start, double... shares) {
        List<CleanEnergyPeriod> list = new ArrayList<>();
        for (int i = 0; i < shares.length; i++) {
            OffsetDateTime from = start.plusMinutes(30L * i);
            list.add(new CleanEnergyPeriod(from, from.plusMinutes(30), shares[i]));
        }
        return list;
    }
    @Test
    void getBestChargeWindow_BestWindowIsNotFirst_ReturnsBestWindow() {
        List<CleanEnergyPeriod> p = periods(50, 50, 50, 50, 90, 90, 90, 90);

        ChargeWindow w = calculator.getBestChargeWindow(p, 4);

        assertEquals(4, w.from());
        assertEquals(7, w.to());
        assertEquals(90.0, w.cleanEnergyShare(), 0.001);
    }

    @Test
    void getBestChargeWindow_WindowCrossesMidnight_ReturnsWindowAcrossMidnight() {
        List<CleanEnergyPeriod> p = periodsFrom(
                OffsetDateTime.of(2026, 11, 30, 23, 0, 0, 0, ZoneOffset.UTC),
                95, 95, 95, 95, 20, 20);

        ChargeWindow w = calculator.getBestChargeWindow(p, 4);

        assertEquals(0, w.from());
        assertEquals(95.0, w.cleanEnergyShare(), 0.001);
    }
}