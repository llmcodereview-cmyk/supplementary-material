package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import br.com.llmcodereview.experiment.dto.response.TaskMetricsResponse;
import br.com.llmcodereview.experiment.repository.ExperimentRunResultRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class ExperimentMetricsServiceTest {

    @Autowired
    private ExperimentMetricsService metricsService;

    @Autowired
    private ExperimentRunResultRepository repository;

    @Test
    void task1CalculatesBinaryClassificationMetrics() {
        repository.deleteAll();
        repository.save(result("run-task-1", 1, "{\"is_merged\": true}", "true"));
        repository.save(result("run-task-1", 1, "{\"is_merged\": false}", "true"));

        TaskMetricsResponse metrics = only(metricsService.calculateMetrics(1, "run-task-1"));

        assertEquals(2, metrics.parsedItems());
        assertEquals(1, metrics.tp());
        assertEquals(1, metrics.fn());
        assertEquals(0.5, metrics.recall());
        assertEquals(2, metrics.totalItems());
    }

    @Test
    void task2CalculatesRankingMetrics() {
        repository.deleteAll();
        repository.save(result("run-task-2", 2, "{\"lines\": [\"[1][1]\", \"[2][2]\"]}", "[\"[2][2]\"]"));

        TaskMetricsResponse metrics = only(metricsService.calculateMetrics(2, "run-task-2"));

        assertEquals(1, metrics.parsedItems());
        assertEquals(0.0, metrics.top1Accuracy());
        assertEquals(1.0, metrics.top3Accuracy());
        assertEquals(0.5, metrics.mrr());
    }

    @Test
    void task3CalculatesTextSimilarityMetrics() {
        repository.deleteAll();
        repository.save(result("run-task-3", 3, "{\"comment\": \"Use null check here.\"}", "[\"Use null check here.\"]"));

        TaskMetricsResponse metrics = only(metricsService.calculateMetrics(3, "run-task-3"));

        assertEquals(1, metrics.parsedItems());
        assertEquals(1.0, metrics.exactMatch());
        assertEquals(1.0, metrics.avgBleu());
        assertEquals(1.0, metrics.avgRouge1());
        assertEquals(1.0, metrics.avgRouge2());
        assertEquals(1.0, metrics.avgRougeL());
        assertEquals(1.0, metrics.avgEditSimilarity());
        assertEquals(1.0, metrics.avgTokenF1());
    }

    private TaskMetricsResponse only(List<TaskMetricsResponse> metrics) {
        assertEquals(1, metrics.size());
        return metrics.get(0);
    }

    private ExperimentRunResult result(String runId, int task, String responseText, String groundTruthJson) {
        return new ExperimentRunResult(
                runId,
                "test-dataset",
                "1",
                task,
                8,
                "test-backend",
                "test-model",
                "test-model",
                0.0,
                null,
                "system",
                "user",
                responseText,
                groundTruthJson,
                1.0
        );
    }
}
