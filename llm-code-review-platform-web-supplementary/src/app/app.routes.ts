import { Routes } from '@angular/router';
import { ClassicExperimentComponent } from './classic-experiment/classic-experiment.component';
import { AgenticExperimentComponent } from './agentic-experiment/agentic-experiment.component';
import { MetricsDashboardComponent } from './metrics-dashboard/metrics-dashboard.component';

export const routes: Routes = [
  { path: 'classic', component: ClassicExperimentComponent },
  { path: 'agentic', component: AgenticExperimentComponent },
  { path: 'dashboard', component: MetricsDashboardComponent },
  { path: '', redirectTo: '/classic', pathMatch: 'full' },
  { path: '**', redirectTo: '/classic' }
];
