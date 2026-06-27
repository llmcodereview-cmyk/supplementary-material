import { CommonModule } from '@angular/common';
import { Component, OnInit, computed, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { BaseChartDirective, provideCharts, withDefaultRegisterables } from 'ng2-charts';
import { ChartConfiguration, ChartData } from 'chart.js';
import { ExperimentApi, TaskMetricsResponse } from '../experiment-api';
type MetricKey =
  | 'accuracy'
  | 'precision'
  | 'recall'
  | 'f1'
  | 'top1Accuracy'
  | 'top3Accuracy'
  | 'top5Accuracy'
  | 'top10Accuracy'
  | 'mrr'
  | 'exactMatch'
  | 'avgBleu'
  | 'avgRouge1'
  | 'avgRouge2'
  | 'avgRougeL'
  | 'avgEditSimilarity'
  | 'avgLatency';

interface BackendView {
  key: string;
  label: string;
  color: string;
}

interface MetricView {
  key: MetricKey;
  label: string;
  description: string;
  percent: boolean;
}

interface ChartPanel {
  title: string;
  subtitle: string;
  data: ChartData<'line'>;
  options: ChartConfiguration['options'];
}

@Component({
  selector: 'app-metrics-dashboard',
  imports: [CommonModule, FormsModule, BaseChartDirective],
  providers: [provideCharts(withDefaultRegisterables())],
  templateUrl: './metrics-dashboard.component.html',
  styleUrl: './metrics-dashboard.component.css',
})
export class MetricsDashboardComponent implements OnInit {
  readonly loading = signal(false);
  readonly error = signal<string | null>(null);
  readonly metricsList = signal<TaskMetricsResponse[]>([]);
  readonly taskFilter = signal<number>(1);
  readonly runIdFilter = signal('');

  constructor(private readonly api: ExperimentApi) {}

  readonly allBackends = computed<BackendView[]>(() => {
    const palette = ['#94a3b8', '#0f766e', '#4f46e5', '#db2777', '#ea580c', '#2563eb', '#16a34a', '#7c3aed'];
    return [...new Set(this.metricsList().map((item) => item.backend))]
      .sort()
      .map((backend, index) => ({
        key: backend,
        label: this.humanizeBackend(backend),
        color: palette[index % palette.length],
      }));
  });

  readonly staticBackends = computed(() =>
    this.allBackends().filter((backend) => !backend.key.includes('agentic-repo')),
  );

  readonly agenticBackends = computed(() =>
    this.allBackends().filter((backend) => backend.key.includes('agentic-repo')),
  );

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.loading.set(true);
    this.error.set(null);

    this.api.getMetrics(this.taskFilter(), this.runIdFilter()).subscribe({
      next: (data) => {
        this.metricsList.set(data);
        this.loading.set(false);
      },
      error: (err) => {
        this.error.set('Falha ao carregar metricas: ' + (err?.message || 'erro desconhecido'));
        this.loading.set(false);
      },
    });
  }

  updateTask(task: number): void {
    this.taskFilter.set(task);
    this.loadData();
  }

  readonly primaryMetric = computed<MetricView>(() => {
    switch (this.taskFilter()) {
      case 1:
        return {
          key: 'f1',
          label: 'F1-Score',
          description: 'Metrica principal do artigo para merge decision.',
          percent: true,
        };
      case 2:
        return {
          key: 'top10Accuracy',
          label: 'Top-10 Accuracy',
          description: 'Metrica principal do artigo para line localization.',
          percent: true,
        };
      case 3:
        return {
          key: 'avgRougeL',
          label: 'ROUGE-L',
          description: 'Metrica principal do artigo para comment generation.',
          percent: true,
        };
      default:
        return {
          key: 'f1',
          label: 'Metric',
          description: '',
          percent: true,
        };
    }
  });

  readonly metricViews = computed<MetricView[]>(() => {
    switch (this.taskFilter()) {
      case 1:
        return [
          { key: 'accuracy', label: 'Accuracy', description: 'Taxa global de acerto.', percent: true },
          { key: 'precision', label: 'Precision', description: 'Precisao para previsoes positivas.', percent: true },
          { key: 'recall', label: 'Recall', description: 'Cobertura dos merges positivos.', percent: true },
          { key: 'f1', label: 'F1-Score', description: 'Equilibrio entre precision e recall.', percent: true },
          { key: 'avgLatency', label: 'Latencia media', description: 'Custo medio por item em segundos.', percent: false },
        ];
      case 2:
        return [
          { key: 'top1Accuracy', label: 'Top-1 Accuracy', description: 'Acerto no primeiro candidato.', percent: true },
          { key: 'top3Accuracy', label: 'Top-3 Accuracy', description: 'Acerto dentro do top-3.', percent: true },
          { key: 'top5Accuracy', label: 'Top-5 Accuracy', description: 'Acerto dentro do top-5.', percent: true },
          { key: 'top10Accuracy', label: 'Top-10 Accuracy', description: 'Acerto dentro do top-10.', percent: true },
          { key: 'mrr', label: 'MRR', description: 'Reciprocal rank medio.', percent: true },
          { key: 'exactMatch', label: 'Exact Match', description: 'Conjunto previsto igual ao real.', percent: true },
          { key: 'avgLatency', label: 'Latencia media', description: 'Custo medio por item em segundos.', percent: false },
        ];
      case 3:
        return [
          { key: 'avgBleu', label: 'BLEU', description: 'BLEU medio conforme o script original.', percent: true },
          { key: 'avgRouge1', label: 'ROUGE-1', description: 'Sobreposicao unigram com stemming.', percent: true },
          { key: 'avgRouge2', label: 'ROUGE-2', description: 'Sobreposicao bigram com stemming.', percent: true },
          { key: 'avgRougeL', label: 'ROUGE-L', description: 'Maior subsequencia comum, conforme o artigo.', percent: true },
          { key: 'avgEditSimilarity', label: 'Edit Similarity', description: 'Similaridade por distancia de edicao.', percent: true },
          { key: 'avgLatency', label: 'Latencia media', description: 'Custo medio por item em segundos.', percent: false },
        ];
      default:
        return [];
    }
  });

  readonly groupedMetrics = computed(() => {
    const groups = this.emptyGroups();
    for (const metric of this.metricsList()) {
      const backend = metric.backend;
      if (groups[backend]?.[metric.contextType]) {
        groups[backend][metric.contextType] = metric;
      }
    }
    return groups;
  });

  readonly overallPrimaryChartData = computed<ChartData<'bar'>>(() => {
    const groups = this.groupedMetrics();
    const primaryMetric = this.primaryMetric();

    return {
      labels: this.contextLabels(),
      datasets: this.allBackends().map((backend) => ({
        data: this.contextRange().map((contextType) =>
          this.toDisplayValue(this.valueForMetric(groups[backend.key][contextType], primaryMetric.key), primaryMetric.percent),
        ),
        label: backend.label,
        backgroundColor: backend.color,
        borderRadius: 4,
      })),
    };
  });

  readonly overallPrimaryChartOptions = computed<ChartConfiguration['options']>(() => ({
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      legend: { position: 'top' },
      title: {
        display: true,
        text: `${this.primaryMetric().label} por contexto`,
      },
    },
    scales: {
      y: {
        min: 0,
        max: this.primaryMetric().percent ? 100 : undefined,
      },
    },
  }));

  readonly overallLatencyChartData = computed<ChartData<'line'>>(() => {
    const groups = this.groupedMetrics();

    return {
      labels: this.contextLabels(),
      datasets: this.allBackends().map((backend) => ({
        data: this.contextRange().map((contextType) => groups[backend.key][contextType].avgLatency),
        label: backend.label,
        borderColor: backend.color,
        backgroundColor: backend.color,
        fill: false,
        tension: 0.25,
      })),
    };
  });

  readonly overallLatencyChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      title: { display: true, text: 'Latencia media por contexto (segundos)' },
    },
  };

  readonly staticPanels = computed(() => this.buildPanels(this.staticBackends(), 'Modo estatico'));
  readonly agenticPanels = computed(() => this.buildPanels(this.agenticBackends(), 'Modo agentic'));

  readonly comparisonChartData = computed<ChartData<'radar'>>(() => {
    const groups = this.groupedMetrics();
    const context = 8;
    const radarViews = this.metricViews().filter((view) => view.key !== 'avgLatency').slice(0, 5);

    return {
      labels: radarViews.map((view) => view.label),
      datasets: this.allBackends().map((backend) => ({
        data: radarViews.map((view) =>
          this.toDisplayValue(this.valueForMetric(groups[backend.key][context], view.key), true),
        ),
        label: `${backend.label} C${context}`,
        borderColor: backend.color,
        backgroundColor: this.withAlpha(backend.color),
        pointBackgroundColor: backend.color,
      })),
    };
  });

  readonly radarChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    maintainAspectRatio: false,
    scales: {
      r: { min: 0, max: 100, ticks: { stepSize: 20 } },
    },
  };

  readonly tableMetricLabels = computed(() => this.metricViews().map((view) => view.label));

  metricSet(metric: TaskMetricsResponse): Array<number | null> {
    return this.metricViews().map((view) => this.toDisplayValue(this.valueForMetric(metric, view.key), view.percent));
  }

  backendLabel(backend: string): string {
    return this.allBackends().find((item) => item.key === backend)?.label || backend;
  }

  formatPercent(value: number | null): string {
    return value === null ? '-' : `${value.toFixed(2)}%`;
  }

  formatValue(value: number | null, percent: boolean): string {
    if (value === null) {
      return '-';
    }
    return percent ? `${value.toFixed(2)}%` : `${value.toFixed(2)}s`;
  }

  private buildPanels(backends: BackendView[], familyLabel: string): ChartPanel[] {
    const groups = this.groupedMetrics();
    return this.metricViews().map((view) => ({
      title: `${view.label} por contexto`,
      subtitle: `${familyLabel}: ${view.description}`,
      data: {
        labels: this.contextLabels(),
        datasets: backends.map((backend) => ({
          data: this.contextRange().map((contextType) =>
            this.toDisplayValue(this.valueForMetric(groups[backend.key][contextType], view.key), view.percent),
          ),
          label: backend.label,
          borderColor: backend.color,
          backgroundColor: backend.color,
          fill: false,
          tension: 0.25,
        })),
      },
      options: this.metricChartOptions(view),
    }));
  }

  private metricChartOptions(view: MetricView): ChartConfiguration['options'] {
    return {
      responsive: true,
      maintainAspectRatio: false,
      plugins: {
        legend: { position: 'top' },
        title: {
          display: true,
          text: view.label,
        },
      },
      scales: {
        y: {
          min: 0,
          max: view.percent ? 100 : undefined,
        },
      },
    };
  }

  private valueForMetric(metric: TaskMetricsResponse, key: MetricKey): number | null {
    switch (key) {
      case 'accuracy':
        return metric.accuracy;
      case 'precision':
        return metric.precision;
      case 'recall':
        return metric.recall;
      case 'f1':
        return metric.f1;
      case 'top1Accuracy':
        return metric.top1Accuracy;
      case 'top3Accuracy':
        return metric.top3Accuracy;
      case 'top5Accuracy':
        return metric.top5Accuracy;
      case 'top10Accuracy':
        return metric.top10Accuracy;
      case 'mrr':
        return metric.mrr;
      case 'exactMatch':
        return metric.exactMatch;
      case 'avgBleu':
        return metric.avgBleu;
      case 'avgRouge1':
        return metric.avgRouge1;
      case 'avgRouge2':
        return metric.avgRouge2;
      case 'avgRougeL':
        return metric.avgRougeL;
      case 'avgEditSimilarity':
        return metric.avgEditSimilarity;
      case 'avgLatency':
        return metric.avgLatency;
      default:
        return null;
    }
  }

  private toDisplayValue(value: number | null, percent: boolean): number | null {
    if (value === null) {
      return null;
    }
    return percent ? value * 100 : value;
  }

  private emptyGroups(): Record<string, Record<number, TaskMetricsResponse>> {
    return this.allBackends().reduce(
      (acc, backend) => {
        acc[backend.key] = {};
        for (const contextType of this.contextRange()) {
          acc[backend.key][contextType] = this.emptyMetric(backend.key, contextType);
        }
        return acc;
      },
      {} as Record<string, Record<number, TaskMetricsResponse>>,
    );
  }

  private emptyMetric(backend: string, contextType: number): TaskMetricsResponse {
    return {
      task: this.taskFilter(),
      contextType,
      backend,
      totalItems: 0,
      parsedItems: 0,
      invalidItems: 0,
      tp: null,
      fp: null,
      tn: null,
      fn: null,
      accuracy: null,
      precision: null,
      recall: null,
      f1: null,
      top1Accuracy: null,
      top3Accuracy: null,
      top5Accuracy: null,
      top10Accuracy: null,
      mrr: null,
      exactMatch: null,
      avgBleu: null,
      avgRouge1: null,
      avgRouge2: null,
      avgRougeL: null,
      avgEditSimilarity: null,
      avgTokenF1: null,
      avgLatency: 0,
    };
  }

  private contextRange(): number[] {
    return [1, 2, 3, 4, 5, 6, 7, 8];
  }

  private contextLabels(): string[] {
    return ['C1', 'C2', 'C3', 'C4', 'C5', 'C6', 'C7', 'C8'];
  }

  private withAlpha(hex: string): string {
    const value = hex.replace('#', '');
    const r = parseInt(value.slice(0, 2), 16);
    const g = parseInt(value.slice(2, 4), 16);
    const b = parseInt(value.slice(4, 6), 16);
    return `rgba(${r}, ${g}, ${b}, 0.2)`;
  }

  private humanizeBackend(backend: string): string {
    const providerLabel = backend.includes('dashscope')
      ? 'DashScope'
      : backend.includes('openai')
        ? 'OpenAI'
        : backend.includes('ollama')
          ? 'Ollama'
          : backend;

    if (backend.includes('agentic-repo')) {
      return `Agent-C+Repo (${providerLabel})`;
    }
    if (backend.includes('static-repo')) {
      return `Static-C+Repo (${providerLabel})`;
    }
    return `Static-C (${providerLabel})`;
  }
}
