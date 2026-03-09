package br.com.facul.arranjoordenado.experiment;

public final class StatsCalculator {

    private StatsCalculator() {
    }

    public static double mean(long[] values) {
        double sum = 0;
        for (long value : values) {
            sum += value;
        }
        return sum / values.length;
    }

    public static double stdDev(long[] values) {
        double mean = mean(values);
        double variance = 0;

        for (long value : values) {
            double diff = value - mean;
            variance += diff * diff;
        }

        variance /= values.length;
        return Math.sqrt(variance);
    }
}
