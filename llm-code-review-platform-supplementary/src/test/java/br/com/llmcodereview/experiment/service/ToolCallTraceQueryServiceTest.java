package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.domain.ExperimentToolCallTrace;
import br.com.llmcodereview.experiment.dto.response.ToolCallTraceResponse;
import br.com.llmcodereview.experiment.repository.ExperimentToolCallTraceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
class ToolCallTraceQueryServiceTest {

    @Autowired
    private ToolCallTraceQueryService service;

    @Autowired
    private ExperimentToolCallTraceRepository repository;

    @Test
    void persistsAndQueriesToolCallTracesByRunAndDatasetItem() {
        repository.deleteAll();
        repository.save(trace("run-a", "item-1"));
        repository.save(trace("run-a", "item-2"));
        repository.save(trace("run-b", "item-1"));

        List<ToolCallTraceResponse> traces = service.findTraces("run-a", "item-1");

        assertEquals(1, traces.size());
        assertEquals("run-a", traces.get(0).runId());
        assertEquals("item-1", traces.get(0).datasetItemId());
        assertEquals("readRepositoryGuidelines", traces.get(0).toolName());
        assertEquals("abc123", traces.get(0).repoContextSha256());
        assertEquals("def456", traces.get(0).outputSha256());
    }

    private ExperimentToolCallTrace trace(String runId, String datasetItemId) {
        return new ExperimentToolCallTrace(
                runId,
                10L,
                datasetItemId,
                2,
                8,
                "langchain4j-ollama-agentic-repo",
                "owner/repo",
                "owner_repo.md",
                "C:/repo_contexts/owner_repo.md",
                true,
                123,
                "abc123",
                "readRepositoryGuidelines",
                null,
                456,
                "def456",
                "preview",
                7L,
                Instant.parse("2026-05-03T00:00:00Z")
        );
    }
}
