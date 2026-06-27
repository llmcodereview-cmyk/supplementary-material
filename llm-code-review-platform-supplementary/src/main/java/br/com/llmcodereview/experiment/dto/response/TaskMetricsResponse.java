package br.com.llmcodereview.experiment.dto.response;

public record TaskMetricsResponse(
        int task,
        int contextType,
        String backend,
        int totalItems,
        int parsedItems,
        int invalidItems,
        Integer tp,
        Integer fp,
        Integer tn,
        Integer fn,
        Double accuracy,
        Double precision,
        Double recall,
        Double f1,
        Double top1Accuracy,
        Double top3Accuracy,
        Double top5Accuracy,
        Double top10Accuracy,
        Double mrr,
        Double exactMatch,
        Double avgBleu,
        Double avgRouge1,
        Double avgRouge2,
        Double avgRougeL,
        Double avgEditSimilarity,
        Double avgTokenF1,
        double avgLatency
) {
}
