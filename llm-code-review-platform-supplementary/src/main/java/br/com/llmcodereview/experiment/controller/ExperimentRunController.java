package br.com.llmcodereview.experiment.controller;

import br.com.llmcodereview.experiment.agent.AgenticExperimentRunService;
import br.com.llmcodereview.experiment.service.ExperimentMetricsService;
import br.com.llmcodereview.experiment.service.ExperimentResultQueryService;
import br.com.llmcodereview.experiment.service.ExperimentRunProgressTracker;
import br.com.llmcodereview.experiment.service.ExperimentRunService;
import br.com.llmcodereview.experiment.service.ToolCallTraceQueryService;
import br.com.llmcodereview.experiment.dto.request.RunExperimentRequest;
import br.com.llmcodereview.experiment.dto.response.AsyncRunExperimentResponse;
import br.com.llmcodereview.experiment.dto.response.ExperimentRunProgressResponse;
import br.com.llmcodereview.experiment.dto.response.ExperimentRunResultResponse;
import br.com.llmcodereview.experiment.dto.response.RunExperimentResponse;
import br.com.llmcodereview.experiment.dto.response.TaskMetricsResponse;
import br.com.llmcodereview.experiment.dto.response.ToolCallTraceResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/experiments")
@RequiredArgsConstructor
public class ExperimentRunController {

    private final ExperimentRunService experimentRunService;
    private final AgenticExperimentRunService agenticExperimentRunService;
    private final ExperimentResultQueryService experimentResultQueryService;
    private final ExperimentRunProgressTracker progressTracker;
    private final ExperimentMetricsService metricsService;
    private final ToolCallTraceQueryService toolCallTraceQueryService;

    @PostMapping("/context-crbench/run")
    public ResponseEntity<RunExperimentResponse> run(@Valid @RequestBody RunExperimentRequest request) throws IOException {
        return ResponseEntity.ok(experimentRunService.run(request));
    }

    @PostMapping("/context-crbench/run-async")
    public ResponseEntity<AsyncRunExperimentResponse> runAsync(@Valid @RequestBody RunExperimentRequest request) throws IOException {
        return ResponseEntity.ok(experimentRunService.runAsync(request));
    }

    @PostMapping("/context-crbench/run-agentic")
    public ResponseEntity<RunExperimentResponse> runAgentic(@Valid @RequestBody RunExperimentRequest request) throws IOException {
        return ResponseEntity.ok(agenticExperimentRunService.run(request));
    }

    @PostMapping("/context-crbench/run-async-agentic")
    public ResponseEntity<AsyncRunExperimentResponse> runAsyncAgentic(@Valid @RequestBody RunExperimentRequest request) throws IOException {
        return ResponseEntity.ok(agenticExperimentRunService.runAsync(request));
    }

    @GetMapping("/context-crbench/progress/{runId}")
    public ResponseEntity<ExperimentRunProgressResponse> progress(@PathVariable String runId) {
        return ResponseEntity.ok(progressTracker.getProgress(runId));
    }

    @GetMapping("/context-crbench/results")
    public ResponseEntity<List<ExperimentRunResultResponse>> results(
            @RequestParam(required = false) Integer task,
            @RequestParam(required = false) Integer contextType,
            @RequestParam(required = false) String modelKey,
            @RequestParam(required = false) String runId,
            @RequestParam(defaultValue = "50") Integer limit
    ) {
        return ResponseEntity.ok(experimentResultQueryService.findResults(task, contextType, modelKey, runId, limit));
    }

    @GetMapping("/context-crbench/metrics")
    public ResponseEntity<List<TaskMetricsResponse>> metrics(
            @RequestParam Integer task,
            @RequestParam(required = false) String runId
    ) {
        return ResponseEntity.ok(metricsService.calculateMetrics(task, runId));
    }

    @GetMapping("/context-crbench/tool-traces")
    public ResponseEntity<List<ToolCallTraceResponse>> toolTraces(
            @RequestParam String runId,
            @RequestParam(required = false) String datasetItemId
    ) {
        return ResponseEntity.ok(toolCallTraceQueryService.findTraces(runId, datasetItemId));
    }
}
