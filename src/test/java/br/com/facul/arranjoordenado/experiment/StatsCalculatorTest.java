package br.com.facul.arranjoordenado.experiment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatsCalculatorTest {

    @Test
    void shouldCalculateMeanAndStdDev() {
        long[] values = {10, 20, 30, 40, 50};

        double mean = StatsCalculator.mean(values);
        double stdDev = StatsCalculator.stdDev(values);

        assertEquals(30.0, mean, 0.0001);
        assertEquals(14.1421, stdDev, 0.0001);
    }
}
