package br.com.facul.arranjoordenado.experiment;

import br.com.facul.arranjoordenado.core.SortOrder;

public record ExperimentResult(
        OperationType operationType,
        InputPattern inputPattern,
        SortOrder sortOrder,
        long[] executionTimes,
        double meanNs,
        double stdDevNs
) {
    public double meanMs() {
        return meanNs / 1_000_000.0;
    }

    public double stdDevMs() {
        return stdDevNs / 1_000_000.0;
    }
}
