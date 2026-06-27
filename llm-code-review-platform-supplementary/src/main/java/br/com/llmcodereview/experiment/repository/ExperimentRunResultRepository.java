package br.com.llmcodereview.experiment.repository;

import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperimentRunResultRepository extends JpaRepository<ExperimentRunResult, Long> {
}
