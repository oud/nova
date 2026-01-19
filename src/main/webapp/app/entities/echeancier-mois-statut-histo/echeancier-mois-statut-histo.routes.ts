import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import EcheancierMoisStatutHistoResolve from './route/echeancier-mois-statut-histo-routing-resolve.service';

const echeancierMoisStatutHistoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/echeancier-mois-statut-histo').then(m => m.EcheancierMoisStatutHisto),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/echeancier-mois-statut-histo-detail').then(m => m.EcheancierMoisStatutHistoDetail),
    resolve: {
      echeancierMoisStatutHisto: EcheancierMoisStatutHistoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/echeancier-mois-statut-histo-update').then(m => m.EcheancierMoisStatutHistoUpdate),
    resolve: {
      echeancierMoisStatutHisto: EcheancierMoisStatutHistoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/echeancier-mois-statut-histo-update').then(m => m.EcheancierMoisStatutHistoUpdate),
    resolve: {
      echeancierMoisStatutHisto: EcheancierMoisStatutHistoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default echeancierMoisStatutHistoRoute;
