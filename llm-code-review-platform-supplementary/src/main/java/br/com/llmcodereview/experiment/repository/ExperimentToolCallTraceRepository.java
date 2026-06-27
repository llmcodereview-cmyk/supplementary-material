package br.com.llmcodereview.experiment.repository;

import br.com.llmcodereview.experiment.domain.ExperimentToolCallTrace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperimentToolCallTraceRepository extends JpaRepository<ExperimentToolCallTrace, Long> {
    List<ExperimentToolCallTrace> findByRunIdOrderByIdAsc(String runId);

    List<ExperimentToolCallTrace> findByRunIdAndDatasetItemIdOrderByIdAsc(String runId, String datasetItemId);
}
