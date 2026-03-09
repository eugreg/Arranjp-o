package br.com.facul.arranjoordenado;

import br.com.facul.arranjoordenado.experiment.ExperimentOrchestrator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ArranjoOrdenadoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArranjoOrdenadoApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(ExperimentOrchestrator orchestrator) {
        return args -> {
            boolean runExperiments = false;
            for (String arg : args) {
                if ("--runExperiments".equalsIgnoreCase(arg)) {
                    runExperiments = true;
                    break;
                }
            }

            if (runExperiments) {
                orchestrator.runAndSaveReports();
            }
        };
    }
}
