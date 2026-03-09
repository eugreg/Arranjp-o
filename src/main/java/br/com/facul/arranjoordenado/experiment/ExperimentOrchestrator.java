package br.com.facul.arranjoordenado.experiment;

import br.com.facul.arranjoordenado.core.SortOrder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class ExperimentOrchestrator {

    private static final int EXECUTIONS = 100;
    private static final int CAPACITY = 100_000;

    private final ExperimentEngine engine;

    public ExperimentOrchestrator(ExperimentEngine engine) {
        this.engine = engine;
    }

    public void runAndSaveReports() throws IOException {
        List<ExperimentResult> insertionResults = runByOperation(OperationType.INSERTION);
        List<ExperimentResult> deletionResults = runByOperation(OperationType.DELETION);

        Path outputDir = Paths.get("output");
        Files.createDirectories(outputDir);

        String report = buildConsoleStyleReport(insertionResults, deletionResults);
        String rawCsv = buildRawCsv(insertionResults, deletionResults);
        String summaryCsv = buildSummaryCsv(insertionResults, deletionResults);

        Files.writeString(outputDir.resolve("resumo.txt"), report, StandardCharsets.UTF_8);
        Files.writeString(outputDir.resolve("dados_raw.csv"), rawCsv, StandardCharsets.UTF_8);
        Files.writeString(outputDir.resolve("resultados_resumo.csv"), summaryCsv, StandardCharsets.UTF_8);

        System.out.println(report);
    }

    private List<ExperimentResult> runByOperation(OperationType operationType) {
        List<ExperimentResult> results = new ArrayList<>();

        for (InputPattern pattern : InputPattern.values()) {
            for (SortOrder sortOrder : SortOrder.values()) {
                System.out.printf("  [%s / %s] executando...%n", modeLabel(pattern), orderLabel(sortOrder));
                ExperimentResult result = operationType == OperationType.INSERTION
                        ? engine.runInsertionExperiment(EXECUTIONS, CAPACITY, sortOrder, pattern)
                        : engine.runDeletionExperiment(EXECUTIONS, CAPACITY, sortOrder, pattern);
                results.add(result);
            }
        }

        return results;
    }

        private String buildConsoleStyleReport(List<ExperimentResult> insertionResults, List<ExperimentResult> deletionResults) {
        StringBuilder sb = new StringBuilder();
                sb.append("=== EXPERIMENTO DE INSERCAO ===\n")
                    .append(String.format("%-20s %-30s %-30s%n", "Insercao", "Ord. Crescente", "Ord. Decrescente"))
                    .append("-".repeat(82)).append('\n')
                    .append(buildTableRows(insertionResults))
                    .append("\n=== EXPERIMENTO DE REMOCAO ===\n")
                    .append(String.format("%-20s %-30s %-30s%n", "Remocao", "Ord. Crescente", "Ord. Decrescente"))
                    .append("-".repeat(82)).append('\n')
                    .append(buildTableRows(deletionResults))
                    .append("\n=== DADOS RAW (CSV) ===\n")
                    .append("operacao,modo_insercao,ordenacao,execucao,tempo_ms\n")
                    .append(buildRawRows(insertionResults, deletionResults));

        return sb.toString();
    }

        private String buildTableRows(List<ExperimentResult> results) {
        Map<InputPattern, Map<SortOrder, ExperimentResult>> matrix = toMatrix(results);

        StringBuilder sb = new StringBuilder();
        for (InputPattern pattern : InputPattern.values()) {
            ExperimentResult asc = matrix.get(pattern).get(SortOrder.ASCENDING);
            ExperimentResult desc = matrix.get(pattern).get(SortOrder.DESCENDING);

                        sb.append(String.format("%-20s %-30s %-30s%n",
                                        modeLabel(pattern),
                                        formatMeanStd(asc),
                                        formatMeanStd(desc)));
        }

        return sb.toString();
    }

        private String buildRawCsv(List<ExperimentResult> insertionResults, List<ExperimentResult> deletionResults) {
        StringBuilder sb = new StringBuilder();
                sb.append("operacao,modo_insercao,ordenacao,execucao,tempo_ms\n")
                    .append(buildRawRows(insertionResults, deletionResults));

        return sb.toString();
    }

        private String buildRawRows(List<ExperimentResult> insertionResults, List<ExperimentResult> deletionResults) {
                StringBuilder sb = new StringBuilder();
                List<ExperimentResult> all = new ArrayList<>();
                all.addAll(insertionResults);
                all.addAll(deletionResults);

                for (ExperimentResult result : all) {
                        for (int i = 0; i < result.executionTimes().length; i++) {
                                double tempoMs = result.executionTimes()[i] / 1_000_000.0;
                                sb.append(operationLabel(result.operationType())).append(',')
                                    .append(modeLabel(result.inputPattern())).append(',')
                                    .append(orderLabel(result.sortOrder())).append(',')
                                    .append(i + 1).append(',')
                                    .append(String.format(Locale.US, "%.4f", tempoMs)).append('\n');
                        }
        }

                return sb.toString();
    }

    private Map<InputPattern, Map<SortOrder, ExperimentResult>> toMatrix(List<ExperimentResult> results) {
        Map<InputPattern, Map<SortOrder, ExperimentResult>> matrix = new EnumMap<>(InputPattern.class);

        for (InputPattern pattern : InputPattern.values()) {
            matrix.put(pattern, new EnumMap<>(SortOrder.class));
        }

        for (ExperimentResult result : results) {
            matrix.get(result.inputPattern()).put(result.sortOrder(), result);
        }

        return matrix;
    }

    private String buildSummaryCsv(List<ExperimentResult> insertionResults, List<ExperimentResult> deletionResults) {
        StringBuilder sb = new StringBuilder();
        sb.append("operacao,modo_insercao,ordenacao,media_ms,desvio_padrao_ms\n");

        List<ExperimentResult> all = new ArrayList<>();
        all.addAll(insertionResults);
        all.addAll(deletionResults);

        for (ExperimentResult result : all) {
            sb.append(operationLabel(result.operationType())).append(',')
              .append(modeLabel(result.inputPattern())).append(',')
              .append(orderLabel(result.sortOrder())).append(',')
              .append(String.format(Locale.US, "%.4f", result.meanMs())).append(',')
              .append(String.format(Locale.US, "%.4f", result.stdDevMs())).append('\n');
        }

        return sb.toString();
    }

    private String formatMeanStd(ExperimentResult result) {
        return String.format(Locale.US, "%.2f +/- %.2f ms", result.meanMs(), result.stdDevMs());
    }

    private String modeLabel(InputPattern pattern) {
        return switch (pattern) {
            case ASCENDING -> "Crescente";
            case DESCENDING -> "Decrescente";
            case RANDOM -> "Aleatorio";
        };
    }

    private String orderLabel(SortOrder sortOrder) {
        return switch (sortOrder) {
            case ASCENDING -> "CRESCENTE";
            case DESCENDING -> "DECRESCENTE";
        };
    }

    private String operationLabel(OperationType operationType) {
        return switch (operationType) {
            case INSERTION -> "insercao";
            case DELETION -> "remocao";
        };
    }
}
