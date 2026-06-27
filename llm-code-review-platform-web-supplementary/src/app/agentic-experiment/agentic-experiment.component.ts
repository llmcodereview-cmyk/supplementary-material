import { CommonModule } from '@angular/common';
import { Component, OnDestroy, OnInit, computed, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

import {
  AsyncRunExperimentResponse,
  ExperimentApi,
  ExperimentResult,
  ExperimentRunProgress,
  RunExperimentRequest,
  RunExperimentResponse,
  TaskMetricsResponse,
  ToolCallTraceResponse,
} from '../experiment-api';

@Component({
  selector: 'app-agentic-experiment',
  imports: [CommonModule, FormsModule],
  templateUrl: './agentic-experiment.component.html',
  styleUrl: './agentic-experiment.component.css',
})
export class AgenticExperimentComponent implements OnInit, OnDestroy {
  private readonly providerDefaults: Record<string, { modelName: string; modelKey: string }> = {
    ollama: { modelName: 'qwen2.5-coder:latest', modelKey: 'qwen2_5_coder_latest_local_agentic' },
    dashscope: { modelName: 'qwen3.5-plus', modelKey: 'qwen3_5_plus_dashscope_agentic' },
    openai: { modelName: 'gpt-5.4', modelKey: 'gpt-5.4_openai_agentic' },
  };

  readonly request = signal<RunExperimentRequest>({
    task: 1,
    contextType: 1,
    provider: 'ollama',
    modelName: 'qwen2.5-coder:latest',
    modelKey: 'qwen2_5_coder_latest_local_agentic',
    finalJsonDir: 'C:\\path\\to\\ContextCRBench\\task1_mini_144',
    limit: 10,
    temperature: 0,
    numCtx: 0,
    datasetName: 'ContextCRBench-Agentic',
    repoContextMode: '',
  });

  readonly resultLimit = signal(50);
  readonly runIdFilter = signal('');
  readonly results = signal<ExperimentResult[]>([]);
  readonly running = signal(false);
  readonly loadingResults = signal(false);
  readonly loadingMetrics = signal(false);
  readonly loadingToolTraces = signal(false);
  readonly error = signal<string | null>(null);
  readonly runResponse = signal<RunExperimentResponse | null>(null);
  readonly asyncRunResponse = signal<AsyncRunExperimentResponse | null>(null);
  readonly progress = signal<ExperimentRunProgress | null>(null);
  readonly toolTraces = signal<ToolCallTraceResponse[]>([]);
  readonly metrics = signal<TaskMetricsResponse | null>(null);

  private progressTimerId: number | null = null;

  readonly taskOneMetrics = computed(() => {
    const taskOneResults = this.results().filter((item) => item.task === 1 && item.predictedIsMerged !== null);
    const counts = taskOneResults.reduce(
      (acc, item) => {
        const predicted = item.predictedIsMerged === 'true';
        const truth = item.groundTruthJson === 'true';

        if (predicted && truth) acc.tp += 1;
        if (predicted && !truth) acc.fp += 1;
        if (!predicted && !truth) acc.tn += 1;
        if (!predicted && truth) acc.fn += 1;

        return acc;
      },
      { tp: 0, fp: 0, tn: 0, fn: 0 },
    );

    const total = counts.tp + counts.fp + counts.tn + counts.fn;
    const precision = counts.tp + counts.fp === 0 ? 0 : counts.tp / (counts.tp + counts.fp);
    const recall = counts.tp + counts.fn === 0 ? 0 : counts.tp / (counts.tp + counts.fn);
    const f1 = precision + recall === 0 ? 0 : (2 * precision * recall) / (precision + recall);

    return {
      ...counts,
      total,
      accuracy: total === 0 ? 0 : ((counts.tp + counts.tn) / total) * 100,
      precision: precision * 100,
      recall: recall * 100,
      f1: f1 * 100,
    };
  });

  readonly displayedRunId = computed(
    () => this.runIdFilter() || this.asyncRunResponse()?.runId || this.runResponse()?.runId || '',
  );
  readonly isTaskOne = computed(() => this.request().task === 1);
  readonly summaryTitle = computed(() => `Resumo Task ${this.request().task}`);
  readonly summaryDescription = computed(() =>
    this.isTaskOne()
      ? 'Progresso da execucao, resultados salvos e rastros das ferramentas.'
      : 'Progresso da execucao e visualizacao dos resultados para a task selecionada.',
  );
  readonly hasMetrics = computed(() => this.metrics() !== null);

  readonly progressPercent = computed(() => {
    const current = this.progress();
    if (!current || current.totalItems === 0) {
      return 0;
    }
    return (current.processedItems / current.totalItems) * 100;
  });

  readonly noToolTraceMessage = computed(() => {
    if (this.loadingToolTraces()) {
      return '';
    }
    if (!this.displayedRunId()) {
      return '';
    }
    if (this.toolTraces().length > 0) {
      return '';
    }
    return 'Nenhum rastro de ferramenta foi encontrado para este runId. Isso normalmente significa que o modelo respondeu sem chamar as ferramentas nesta execucao.';
  });

  constructor(private readonly api: ExperimentApi) {}

  ngOnInit(): void {
    this.loadResults();
  }

  ngOnDestroy(): void {
    this.clearProgressTimer();
  }

  updateRequest<K extends keyof RunExperimentRequest>(key: K, value: RunExperimentRequest[K]): void {
    this.request.update((current) => ({ ...current, [key]: value }));
  }

  updateProvider(provider: string): void {
    const defaults = this.providerDefaults[provider] ?? this.providerDefaults['ollama'];
    this.request.update((current) => ({
      ...current,
      provider,
      modelName: defaults.modelName,
      modelKey: defaults.modelKey,
    }));
  }

  updateRunIdFilter(value: string): void {
    this.runIdFilter.set(value);
  }

  clearRunIdFilter(): void {
    this.runIdFilter.set('');
    this.loadResults();
  }

  runExperiment(): void {
    this.running.set(true);
    this.error.set(null);
    this.runResponse.set(null);
    this.asyncRunResponse.set(null);
    this.progress.set(null);
    this.toolTraces.set([]);
    this.clearProgressTimer();

    this.api.runExperimentAgenticAsync(this.request()).subscribe({
      next: (response) => {
        this.asyncRunResponse.set(response);
        this.runIdFilter.set(response.runId);
        this.pollProgress(response.runId);
      },
      error: (err) => {
        this.error.set(this.formatError(err));
        this.running.set(false);
      },
    });
  }

  loadResults(runIdOverride?: string): void {
    this.loadingResults.set(true);
    this.error.set(null);

    const current = this.request();
    const effectiveRunId = runIdOverride ?? this.runIdFilter();
    this.api
      .getResults({
        task: current.task,
        contextType: current.contextType,
        modelKey: current.modelKey,
        runId: effectiveRunId,
        limit: this.resultLimit(),
      })
      .subscribe({
        next: (results) => {
          this.results.set(results);
          this.loadingResults.set(false);
          this.loadMetrics(effectiveRunId, results);
        },
        error: (err) => {
          this.error.set(this.formatError(err));
          this.loadingResults.set(false);
          this.metrics.set(null);
        },
      });
  }

  loadMetrics(runIdOverride?: string, resultsOverride?: ExperimentResult[]): void {
    this.loadingMetrics.set(true);
    const effectiveRunId = runIdOverride ?? this.runIdFilter();
    const expectedBackend = this.currentBackend(resultsOverride ?? this.results());

    this.api.getMetrics(this.request().task, effectiveRunId).subscribe({
      next: (metricsList) => {
        const metric =
          metricsList.find(
            (item) => item.contextType === this.request().contextType && item.backend === expectedBackend,
          ) || null;
        this.metrics.set(metric);
        this.loadingMetrics.set(false);
      },
      error: () => {
        this.metrics.set(null);
        this.loadingMetrics.set(false);
      },
    });
  }

  pollProgress(runId: string): void {
    this.api.getProgress(runId).subscribe({
      next: (progress) => {
        this.progress.set(progress);

        if (progress.status === 'COMPLETED') {
          this.running.set(false);
          this.clearProgressTimer();
          this.loadResults(runId);
          this.loadToolTraces(runId);
          return;
        }

        if (progress.status === 'FAILED') {
          this.running.set(false);
          this.error.set(progress.errorMessage || 'Execucao falhou.');
          this.clearProgressTimer();
          return;
        }

        this.running.set(true);
        this.scheduleNextPoll(runId);
      },
      error: (err) => {
        this.error.set(this.formatError(err));
        this.running.set(false);
        this.clearProgressTimer();
      },
    });
  }

  scheduleNextPoll(runId: string): void {
    this.clearProgressTimer();
    this.progressTimerId = window.setTimeout(() => this.pollProgress(runId), 1200);
  }

  clearProgressTimer(): void {
    if (this.progressTimerId !== null) {
      window.clearTimeout(this.progressTimerId);
      this.progressTimerId = null;
    }
  }

  formatPercent(value: number): string {
    return value.toFixed(2);
  }

  formatMetricPercent(value: number | null | undefined): string {
    if (value === null || value === undefined) {
      return '-';
    }
    return `${(value * 100).toFixed(2)}%`;
  }

  formatSeconds(value: number | null | undefined): string {
    if (value === null || value === undefined) {
      return '-';
    }
    return `${value.toFixed(1)}s`;
  }

  predictionLabel(item: ExperimentResult): string {
    return item.predictionSummary || '-';
  }

  groundTruthLabel(item: ExperimentResult): string {
    return item.groundTruthSummary || item.groundTruthJson || '-';
  }

  currentBackend(results: ExperimentResult[]): string {
    if (results[0]?.backend) {
      return results[0].backend;
    }

    return this.request().provider === 'dashscope'
      ? 'langchain4j-dashscope-agentic-repo'
      : this.request().provider === 'openai'
        ? 'langchain4j-openai-agentic-repo'
        : 'langchain4j-ollama-agentic-repo';
  }

  usesBooleanBadge(item: ExperimentResult): boolean {
    return item.task === 1;
  }

  tablePreview(value: string | null | undefined, maxChars = 220): string {
    if (!value) {
      return '-';
    }
    const normalized = value.replace(/\s+/g, ' ').trim();
    if (normalized.length <= maxChars) {
      return normalized;
    }
    return `${normalized.slice(0, maxChars - 3)}...`;
  }

  loadToolTraces(runIdOverride?: string): void {
    const runId = runIdOverride ?? this.displayedRunId();
    if (!runId) {
      this.toolTraces.set([]);
      return;
    }

    this.loadingToolTraces.set(true);
    this.api.getToolTraces(runId).subscribe({
      next: (traces) => {
        this.toolTraces.set(traces);
        this.loadingToolTraces.set(false);
      },
      error: (err) => {
        this.error.set(this.formatError(err));
        this.loadingToolTraces.set(false);
      },
    });
  }

  private formatError(err: unknown): string {
    if (typeof err === 'object' && err !== null && 'message' in err) {
      return String((err as { message: unknown }).message);
    }

    return 'Falha ao comunicar com a API.';
  }
}

