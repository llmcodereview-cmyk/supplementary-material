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
@Table(name = "experiment_tool_call_traces")
public class ExperimentToolCallTrace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 36, nullable = false)
    private String runId;

    @Column(nullable = false)
    private Long experimentRunResultId;

    @Column(nullable = false)
    private String datasetItemId;

    @Column(nullable = false)
    private Integer task;

    @Column(nullable = false)
    private Integer contextType;

    @Column(nullable = false)
    private String backend;

    @Column(nullable = false)
    private String repoFullName;

    @Column(nullable = false)
    private String repoContextFileName;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String repoContextPath;

    @Column(nullable = false)
    private Boolean repoContextFound;

    @Column(nullable = false)
    private Integer repoContextChars;

    @Column(nullable = false, length = 64)
    private String repoContextSha256;

    @Column(nullable = false)
    private String toolName;

    @Column(columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String inputText;

    @Column(nullable = false)
    private Integer outputChars;

    @Column(nullable = false, length = 64)
    private String outputSha256;

    @Column(nullable = false, columnDefinition = "TEXT")
    @JdbcTypeCode(SqlTypes.LONGVARCHAR)
    private String outputPreview;

    @Column(nullable = false)
    private Long durationMillis;

    @Column(nullable = false)
    private Instant calledAt;

    protected ExperimentToolCallTrace() {
    }

    public ExperimentToolCallTrace(
            String runId,
            Long experimentRunResultId,
            String datasetItemId,
            Integer task,
            Integer contextType,
            String backend,
            String repoFullName,
            String repoContextFileName,
            String repoContextPath,
            Boolean repoContextFound,
            Integer repoContextChars,
            String repoContextSha256,
            String toolName,
            String inputText,
            Integer outputChars,
            String outputSha256,
            String outputPreview,
            Long durationMillis,
            Instant calledAt
    ) {
        this.runId = runId;
        this.experimentRunResultId = experimentRunResultId;
        this.datasetItemId = datasetItemId;
        this.task = task;
        this.contextType = contextType;
        this.backend = backend;
        this.repoFullName = repoFullName;
        this.repoContextFileName = repoContextFileName;
        this.repoContextPath = repoContextPath;
        this.repoContextFound = repoContextFound;
        this.repoContextChars = repoContextChars;
        this.repoContextSha256 = repoContextSha256;
        this.toolName = toolName;
        this.inputText = inputText;
        this.outputChars = outputChars;
        this.outputSha256 = outputSha256;
        this.outputPreview = outputPreview;
        this.durationMillis = durationMillis;
        this.calledAt = calledAt;
    }

    public Long getId() {
        return id;
    }

    public String getRunId() {
        return runId;
    }

    public Long getExperimentRunResultId() {
        return experimentRunResultId;
    }

    public String getDatasetItemId() {
        return datasetItemId;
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

    public String getRepoFullName() {
        return repoFullName;
    }

    public String getRepoContextFileName() {
        return repoContextFileName;
    }

    public String getRepoContextPath() {
        return repoContextPath;
    }

    public Boolean getRepoContextFound() {
        return repoContextFound;
    }

    public Integer getRepoContextChars() {
        return repoContextChars;
    }

    public String getRepoContextSha256() {
        return repoContextSha256;
    }

    public String getToolName() {
        return toolName;
    }

    public String getInputText() {
        return inputText;
    }

    public Integer getOutputChars() {
        return outputChars;
    }

    public String getOutputSha256() {
        return outputSha256;
    }

    public String getOutputPreview() {
        return outputPreview;
    }

    public Long getDurationMillis() {
        return durationMillis;
    }

    public Instant getCalledAt() {
        return calledAt;
    }
}
