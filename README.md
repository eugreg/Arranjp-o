# Arranjo Ordenado (Java + Spring)

Implementação da estrutura `ArranjoOrdenado` para inteiros, com suporte a ordenação:

- crescente (`ASCENDING`)
- decrescente (`DESCENDING`)

O projeto também executa os experimentos científicos de **inserção** e **exclusão** conforme solicitado, no mesmo estilo do repositório de referência.

## Estrutura principal

- [src/main/java/br/com/facul/arranjoordenado/core/OrderedArray.java](src/main/java/br/com/facul/arranjoordenado/core/OrderedArray.java)
- [src/main/java/br/com/facul/arranjoordenado/core/SortOrder.java](src/main/java/br/com/facul/arranjoordenado/core/SortOrder.java)
- [src/main/java/br/com/facul/arranjoordenado/experiment/ExperimentEngine.java](src/main/java/br/com/facul/arranjoordenado/experiment/ExperimentEngine.java)
- [src/main/java/br/com/facul/arranjoordenado/experiment/ExperimentOrchestrator.java](src/main/java/br/com/facul/arranjoordenado/experiment/ExperimentOrchestrator.java)

## Metodologia implementada

- Capacidade da estrutura: `100.000`
- Número de execuções por cenário: `100`
- Cenários de entrada:
  - crescente
  - decrescente
  - aleatória (`java.util.Random`)
- Métricas salvas:
  - tempo total por execução (`System.nanoTime()`)
  - média
  - desvio padrão

## Como rodar os testes

```bash
mvn test
```

## Como executar os experimentos

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--runExperiments
```

Arquivos gerados:

- [output/resumo.txt](output/resumo.txt)
- [output/dados_raw.csv](output/dados_raw.csv)
- [output/resultados_resumo.csv](output/resultados_resumo.csv)

## Apresentação

Foi incluído um roteiro pronto para slides em [docs/PRESENTACAO.md](docs/PRESENTACAO.md), com:

- UML da estrutura
- trechos de implementação
- tabela de resultados
- análise e conclusão
