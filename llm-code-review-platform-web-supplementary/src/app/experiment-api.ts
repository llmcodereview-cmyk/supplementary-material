import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface RunExperimentRequest {
  task: number;
  contextType: number;
  provider: string;
  modelName: string;
  modelKey: string;
  finalJsonDir: string;
  limit: number;
  temperature: number;
  numCtx: number;
  datasetName: string;
  repoContextMode?: string;
}

export interface RunExperimentResponse {
  saved: number;
  runId: string;
  datasetName: string;
  task: number;
  contextType: number;
  modelName: string;
  modelKey: string;
}

export interface AsyncRunExperimentResponse {
  runId: string;
  status: string;
  requestedItems: number;
  datasetName: string;
  task: number;
  contextType: number;
  modelName: string;
  modelKey: string;
}

export interface ExperimentRunProgress {
  runId: string;
  status: string;
  totalItems: number;
  processedItems: number;
  savedItems: number;
  currentDatasetItemId: string | null;
  currentStep: string | null;
  errorMessage: string | null;
  startedAt: string;
  finishedAt: string | null;
  elapsedSeconds: number | null;
  estimatedRemainingSeconds: number | null;
  datasetName: string;
  task: number;
  contextType: number;
  modelName: string;
  modelKey: string;
}

export interface ExperimentResult {
  id: number;
  runId: string | null;
  datasetName: string;
  datasetItemId: string;
  task: number;
  contextType: number;
  backend: string;
  modelName: string;
  modelKey: string;
  temperature: number;
  numCtx: number | null;
  predictedIsMerged: string | null;
  predictedLinesJson: string | null;
  predictedComment: string | null;
  predictionSummary: string;
  groundTruthJson: string;
  groundTruthSummary: string;
  latencySeconds: number | null;
  createdAt: string;
  responseText: string;
  systemPrompt: string;
  userPrompt: string;
}

export interface ResultFilters {
  task?: number;
  contextType?: number;
  modelKey?: string;
  runId?: string;
  limit?: number;
}

export interface TaskMetricsResponse {
  task: number;
  contextType: number;
  backend: string;
  totalItems: number;
  parsedItems: number;
  invalidItems: number;
  tp: number | null;
  fp: number | null;
  tn: number | null;
  fn: number | null;
  accuracy: number | null;
  precision: number | null;
  recall: number | null;
  f1: number | null;
  top1Accuracy: number | null;
  top3Accuracy: number | null;
  top5Accuracy: number | null;
  top10Accuracy: number | null;
  mrr: number | null;
  exactMatch: number | null;
  avgBleu: number | null;
  avgRouge1: number | null;
  avgRouge2: number | null;
  avgRougeL: number | null;
  avgEditSimilarity: number | null;
  avgTokenF1: number | null;
  avgLatency: number;
}

export interface ToolCallTraceResponse {
  id: number;
  runId: string;
  experimentRunResultId: number;
  datasetItemId: string;
  task: number;
  contextType: number;
  backend: string;
  repoFullName: string;
  repoContextFileName: string;
  repoContextPath: string;
  repoContextFound: boolean;
  repoContextChars: number;
  repoContextSha256: string;
  toolName: string;
  inputText: string | null;
  outputChars: number;
  outputSha256: string;
  outputPreview: string;
  durationMillis: number;
  calledAt: string;
}

@Injectable({ providedIn: 'root' })
export class ExperimentApi {
  private readonly baseUrl = 'http://localhost:8080/api/experiments/context-crbench';

  constructor(private readonly http: HttpClient) {}

  runExperiment(request: RunExperimentRequest): Observable<RunExperimentResponse> {
    return this.http.post<RunExperimentResponse>(`${this.baseUrl}/run`, request);
  }

  runExperimentAsync(request: RunExperimentRequest): Observable<AsyncRunExperimentResponse> {
    return this.http.post<AsyncRunExperimentResponse>(`${this.baseUrl}/run-async`, request);
  }

  runExperimentAgentic(request: RunExperimentRequest): Observable<RunExperimentResponse> {
    return this.http.post<RunExperimentResponse>(`${this.baseUrl}/run-agentic`, request);
  }

  runExperimentAgenticAsync(request: RunExperimentRequest): Observable<AsyncRunExperimentResponse> {
    return this.http.post<AsyncRunExperimentResponse>(`${this.baseUrl}/run-async-agentic`, request);
  }

  getProgress(runId: string): Observable<ExperimentRunProgress> {
    return this.http.get<ExperimentRunProgress>(`${this.baseUrl}/progress/${runId}`);
  }

  getResults(filters: ResultFilters): Observable<ExperimentResult[]> {
    let params = new HttpParams();

    if (filters.task) {
      params = params.set('task', filters.task);
    }

    if (filters.contextType) {
      params = params.set('contextType', filters.contextType);
    }

    if (filters.modelKey?.trim()) {
      params = params.set('modelKey', filters.modelKey.trim());
    }

    if (filters.runId?.trim()) {
      params = params.set('runId', filters.runId.trim());
    }

    if (filters.limit) {
      params = params.set('limit', filters.limit);
    }

    return this.http.get<ExperimentResult[]>(`${this.baseUrl}/results`, { params });
  }

  getMetrics(task: number, runId?: string): Observable<TaskMetricsResponse[]> {
    let params = new HttpParams().set('task', task);
    if (runId?.trim()) {
      params = params.set('runId', runId.trim());
    }
    return this.http.get<TaskMetricsResponse[]>(`${this.baseUrl}/metrics`, { params });
  }

  getToolTraces(runId: string, datasetItemId?: string): Observable<ToolCallTraceResponse[]> {
    let params = new HttpParams().set('runId', runId);
    if (datasetItemId?.trim()) {
      params = params.set('datasetItemId', datasetItemId.trim());
    }
    return this.http.get<ToolCallTraceResponse[]>(`${this.baseUrl}/tool-traces`, { params });
  }
}
