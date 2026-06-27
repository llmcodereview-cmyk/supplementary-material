package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.domain.ExperimentToolCallTrace;
import br.com.llmcodereview.experiment.dto.response.ToolCallTraceResponse;
import br.com.llmcodereview.experiment.repository.ExperimentToolCallTraceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ToolCallTraceQueryService {

    private final ExperimentToolCallTraceRepository repository;

    public List<ToolCallTraceResponse> findTraces(String runId, String datasetItemId) {
        if (runId == null || runId.isBlank()) {
            return List.of();
        }

        List<ExperimentToolCallTrace> traces = datasetItemId == null || datasetItemId.isBlank()
                ? repository.findByRunIdOrderByIdAsc(runId)
                : repository.findByRunIdAndDatasetItemIdOrderByIdAsc(runId, datasetItemId);

        return traces.stream().map(this::toResponse).toList();
    }

    private ToolCallTraceResponse toResponse(ExperimentToolCallTrace trace) {
        return new ToolCallTraceResponse(
                trace.getId(),
                trace.getRunId(),
                trace.getExperimentRunResultId(),
                trace.getDatasetItemId(),
                trace.getTask(),
                trace.getContextType(),
                trace.getBackend(),
                trace.getRepoFullName(),
                trace.getRepoContextFileName(),
                trace.getRepoContextPath(),
                trace.getRepoContextFound(),
                trace.getRepoContextChars(),
                trace.getRepoContextSha256(),
                trace.getToolName(),
                trace.getInputText(),
                trace.getOutputChars(),
                trace.getOutputSha256(),
                trace.getOutputPreview(),
                trace.getDurationMillis(),
                trace.getCalledAt()
        );
    }
}
