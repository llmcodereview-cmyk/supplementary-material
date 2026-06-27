package br.com.llmcodereview.experiment.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Entity
@Table(name = "experiment_run_results")
public class ExperimentRunResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 36)
    private String runId;

    @Column(nullable = false)
    private String datasetName;

    @Column(nullable = false)
    private String datasetItemId;

    @Column(nullable = false)
    private String repoFullName;

    @Column(nullable = false)
    private String programmingLanguage;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String sourceDatasetFile;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String rawDatasetItemJson;

    @Column(nullable = false)
    private Integer task;

    @Column(nullable = false)
    private Integer contextType;

    @Column(nullable = false)
    private String backend;

    @Column(nullable = false)
    private String modelName;

    @Column(nullable = false)
    private String modelKey;

    @Column(nullable = false)
    private Double temperature;

    private Integer numCtx;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String systemPrompt;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String userPrompt;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String responseText;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String groundTruthJson;

    private Integer groundTruthCount;

    @Column(columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String parsedReason;

    @Column(columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String parsedContextAnalysis;

    @Column(columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String parsedLinesJson;

    @Column(columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String parsedComment;

    @Column(nullable = false)
    private Boolean responseValidJson;

    @Column(columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String responseParseError;

    private Double latencySeconds;

    @Column(nullable = false)
    private Instant createdAt;

    protected ExperimentRunResult() {
    }

    public ExperimentRunResult(
            String runId,
            String datasetName,
            String datasetItemId,
            Integer task,
            Integer contextType,
            String backend,
            String modelName,
            String modelKey,
            Double temperature,
            Integer numCtx,
            String systemPrompt,
            String userPrompt,
            String responseText,
            String groundTruthJson,
            Double latencySeconds
    ) {
        this(
                runId,
                datasetName,
                datasetItemId,
                "",
                "",
                "",
                "{}",
                task,
                contextType,
                backend,
                modelName,
                modelKey,
                temperature,
                numCtx,
                systemPrompt,
                userPrompt,
                responseText,
                groundTruthJson,
                0,
                null,
                null,
                null,
                null,
                false,
                null,
                latencySeconds
        );
    }

    public ExperimentRunResult(
            String runId,
            String datasetName,
            String datasetItemId,
            String repoFullName,
            String programmingLanguage,
            String sourceDatasetFile,
            String rawDatasetItemJson,
            Integer task,
            Integer contextType,
            String backend,
            String modelName,
            String modelKey,
            Double temperature,
            Integer numCtx,
            String systemPrompt,
            String userPrompt,
            String responseText,
            String groundTruthJson,
            Integer groundTruthCount,
            String parsedReason,
            String parsedContextAnalysis,
            String parsedLinesJson,
            String parsedComment,
            Boolean responseValidJson,
            String responseParseError,
            Double latencySeconds
    ) {
        this.runId = runId;
        this.datasetName = datasetName;
        this.datasetItemId = datasetItemId;
        this.repoFullName = repoFullName;
        this.programmingLanguage = programmingLanguage;
        this.sourceDatasetFile = sourceDatasetFile;
        this.rawDatasetItemJson = rawDatasetItemJson;
        this.task = task;
        this.contextType = contextType;
        this.backend = backend;
        this.modelName = modelName;
        this.modelKey = modelKey;
        this.temperature = temperature;
        this.numCtx = numCtx;
        this.systemPrompt = systemPrompt;
        this.userPrompt = userPrompt;
        this.responseText = responseText;
        this.groundTruthJson = groundTruthJson;
        this.groundTruthCount = groundTruthCount;
        this.parsedReason = parsedReason;
        this.parsedContextAnalysis = parsedContextAnalysis;
        this.parsedLinesJson = parsedLinesJson;
        this.parsedComment = parsedComment;
        this.responseValidJson = responseValidJson;
        this.responseParseError = responseParseError;
        this.latencySeconds = latencySeconds;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getRunId() {
        return runId;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public String getDatasetItemId() {
        return datasetItemId;
    }

    public String getRepoFullName() {
        return repoFullName;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public String getSourceDatasetFile() {
        return sourceDatasetFile;
    }

    public String getRawDatasetItemJson() {
        return rawDatasetItemJson;
    }

    public Integer getTask() {
        return task;
    }

    public Integer getContextType() {
        return contextType;
    }

    public String getBackend() {
        return backend;
    }

    public String getModelName() {
        return modelName;
    }

    public String getModelKey() {
        return modelKey;
    }

    public Double getTemperature() {
        return temperature;
    }

    public Integer getNumCtx() {
        return numCtx;
    }

    public String getSystemPrompt() {
        return systemPrompt;
    }

    public String getUserPrompt() {
        return userPrompt;
    }

    public String getResponseText() {
        return responseText;
    }

    public String getGroundTruthJson() {
        return groundTruthJson;
    }

    public Integer getGroundTruthCount() {
        return groundTruthCount;
    }

    public String getParsedReason() {
        return parsedReason;
    }

    public String getParsedContextAnalysis() {
        return parsedContextAnalysis;
    }

    public String getParsedLinesJson() {
        return parsedLinesJson;
    }

    public String getParsedComment() {
        return parsedComment;
    }

    public Boolean getResponseValidJson() {
        return responseValidJson;
    }

    public String getResponseParseError() {
        return responseParseError;
    }

    public Double getLatencySeconds() {
        return latencySeconds;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
