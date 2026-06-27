package br.com.llmcodereview.experiment.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RunExperimentRequest(
        @NotNull @Min(1) @Max(3) Integer task,
        @NotNull @Min(1) @Max(8) Integer contextType,
        String provider,
        @NotBlank String modelName,
        @NotBlank String modelKey,
        @NotBlank String finalJsonDir,
        Integer limit,
        Double temperature,
        Integer numCtx,
        String datasetName,
        String repoContextMode
) {
}
