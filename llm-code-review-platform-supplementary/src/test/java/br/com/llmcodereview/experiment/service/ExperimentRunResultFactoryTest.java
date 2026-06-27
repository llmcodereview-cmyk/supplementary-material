package br.com.llmcodereview.experiment.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExperimentRunResultFactoryTest {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ExperimentRunResultFactory factory = new ExperimentRunResultFactory(objectMapper);

    @Test
    void populatesTask1StructuredColumns() throws Exception {
        JsonNode datasetItem = objectMapper.readTree("""
                {
                  "id": 1,
                  "full_name": "owner/repo",
                  "lang": "java",
                  "merged": false
                }
                """);

        var result = factory.create(
                "run-1",
                "dataset",
                datasetItem,
                Path.of("C:/tmp/1.json"),
                1,
                8,
                "backend",
                "model",
                "model-key",
                0.0,
                0,
                "system",
                "user",
                "{\"is_merged\":true,\"reason\":\"bad merge\",\"context_analysis\":\"breaks API\"}",
                1.2
        );

        assertEquals("owner/repo", result.getRepoFullName());
        assertEquals("java", result.getProgrammingLanguage());
        assertTrue(result.getSourceDatasetFile().endsWith("1.json"));
        assertTrue(result.getRawDatasetItemJson().contains("\"full_name\":\"owner/repo\""));
        assertEquals("false", result.getGroundTruthJson());
        assertEquals(1, result.getGroundTruthCount());
        assertEquals("bad merge", result.getParsedReason());
        assertEquals("breaks API", result.getParsedContextAnalysis());
        assertNull(result.getParsedLinesJson());
        assertNull(result.getParsedComment());
        assertTrue(result.getResponseValidJson());
        assertNull(result.getResponseParseError());
    }

    @Test
    void populatesTask2AndTask3StructuredColumns() throws Exception {
        JsonNode task2Item = objectMapper.readTree("""
                {
                  "id": 2,
                  "full_name": "owner/repo2",
                  "lang": "python",
                  "comment_lines": ["[10][11]", "[][12]"]
                }
                """);
        JsonNode task3Item = objectMapper.readTree("""
                {
                  "id": 3,
                  "full_name": "owner/repo3",
                  "lang": "rust",
                  "review_comment": ["first review", "second review"]
                }
                """);

        var task2Result = factory.create(
                "run-2",
                "dataset",
                task2Item,
                Path.of("C:/tmp/2.json"),
                2,
                1,
                "backend",
                "model",
                "model-key",
                0.0,
                0,
                "system",
                "user",
                "{\"lines\":[\"[10][11]\",\"[][12]\"],\"reason\":\"ranked by suspicion\"}",
                2.3
        );
        var task3Result = factory.create(
                "run-3",
                "dataset",
                task3Item,
                Path.of("C:/tmp/3.json"),
                3,
                1,
                "backend",
                "model",
                "model-key",
                0.0,
                0,
                "system",
                "user",
                """
                ```json
                {"comment":"Please update the docs."}
                ```
                """,
                3.4
        );

        assertEquals("[\"[10][11]\",\"[][12]\"]", task2Result.getParsedLinesJson());
        assertEquals("ranked by suspicion", task2Result.getParsedReason());
        assertEquals("[\"[10][11]\",\"[][12]\"]", task2Result.getGroundTruthJson());
        assertEquals(2, task2Result.getGroundTruthCount());

        assertEquals("Please update the docs.", task3Result.getParsedComment());
        assertNull(task3Result.getParsedLinesJson());
        assertEquals("[\"first review\",\"second review\"]", task3Result.getGroundTruthJson());
        assertEquals(2, task3Result.getGroundTruthCount());
        assertTrue(task3Result.getResponseValidJson());
    }

    @Test
    void storesParseStatusWhenResponseIsInvalidJson() throws Exception {
        JsonNode datasetItem = objectMapper.readTree("""
                {
                  "id": 4,
                  "full_name": "owner/repo4",
                  "lang": "c",
                  "merged": true
                }
                """);

        var result = factory.create(
                "run-4",
                "dataset",
                datasetItem,
                Path.of("C:/tmp/4.json"),
                1,
                1,
                "backend",
                "model",
                "model-key",
                0.0,
                0,
                "system",
                "user",
                "not-json",
                0.9
        );

        assertFalse(result.getResponseValidJson());
        assertNotNull(result.getResponseParseError());
        assertNull(result.getParsedReason());
        assertNull(result.getParsedContextAnalysis());
    }
}
