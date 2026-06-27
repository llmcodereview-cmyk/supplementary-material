package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import br.com.llmcodereview.experiment.dto.response.ExperimentRunResultResponse;
import br.com.llmcodereview.experiment.repository.ExperimentRunResultRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class ExperimentResultQueryServiceTest {

    @Autowired
    private ExperimentResultQueryService service;

    @Autowired
    private ExperimentRunResultRepository repository;

    @Test
    void exposesTaskAwarePredictionSummaries() {
        repository.deleteAll();
        repository.save(result("1", 1, "{\"is_merged\": true}", "true"));
        repository.save(result("2", 2, "{\"lines\": [\"[10][10]\", \"[][11]\"]}", "[\"[10][10]\"]"));
        repository.save(result("3", 3, "{\"comment\": \"Use null check here.\"}", "[\"Use null check here.\"]"));

        List<ExperimentRunResultResponse> results = service.findResults(null, null, null, null, 10);

        assertEquals("true", results.get(0).predictionSummary());
        assertEquals("[\"[10][10]\",\"[][11]\"]", results.get(1).predictionSummary());
        assertEquals("Use null check here.", results.get(2).predictionSummary());
        assertEquals("Use null check here.", results.get(2).groundTruthSummary());
    }

    private ExperimentRunResult result(String datasetItemId, int task, String responseText, String groundTruthJson) {
        return new ExperimentRunResult(
                "run-results",
                "dataset",
                datasetItemId,
                task,
                8,
                "backend",
                "model",
                "model-key",
                0.0,
                0,
                "system",
                "user",
                responseText,
                groundTruthJson,
                1.0
        );
    }
}
