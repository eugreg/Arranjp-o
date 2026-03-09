package br.com.facul.arranjoordenado.experiment;

import br.com.facul.arranjoordenado.core.OrderedArray;
import br.com.facul.arranjoordenado.core.SortOrder;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class ExperimentEngine {

    public ExperimentResult runInsertionExperiment(int executions, int capacity, SortOrder sortOrder, InputPattern pattern) {
        long[] times = new long[executions];
        Random random = new Random(42);

        for (int execution = 0; execution < executions; execution++) {
            OrderedArray orderedArray = new OrderedArray(capacity, sortOrder);
            int[] values = pattern.generate(capacity, random);

            long t1 = System.nanoTime();
            for (int value : values) {
                orderedArray.insert(value);
            }
            long t2 = System.nanoTime();

            times[execution] = t2 - t1;
        }

        return new ExperimentResult(
                OperationType.INSERTION,
                pattern,
                sortOrder,
                times,
                StatsCalculator.mean(times),
                StatsCalculator.stdDev(times)
        );
    }

    public ExperimentResult runDeletionExperiment(int executions, int capacity, SortOrder sortOrder, InputPattern pattern) {
        long[] times = new long[executions];
        Random random = new Random(42);

        for (int execution = 0; execution < executions; execution++) {
            OrderedArray orderedArray = new OrderedArray(capacity, sortOrder);
            int[] values = pattern.generate(capacity, random);

            for (int value : values) {
                orderedArray.insert(value);
            }

            long t1 = System.nanoTime();
            for (int value : values) {
                orderedArray.delete(value);
            }
            long t2 = System.nanoTime();

            times[execution] = t2 - t1;
        }

        return new ExperimentResult(
                OperationType.DELETION,
                pattern,
                sortOrder,
                times,
                StatsCalculator.mean(times),
                StatsCalculator.stdDev(times)
        );
    }
}
