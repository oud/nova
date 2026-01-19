import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import StatutDossierResolve from './route/statut-dossier-routing-resolve.service';

const statutDossierRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/statut-dossier').then(m => m.StatutDossier),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/statut-dossier-detail').then(m => m.StatutDossierDetail),
    resolve: {
      statutDossier: StatutDossierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/statut-dossier-update').then(m => m.StatutDossierUpdate),
    resolve: {
      statutDossier: StatutDossierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/statut-dossier-update').then(m => m.StatutDossierUpdate),
    resolve: {
      statutDossier: StatutDossierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default statutDossierRoute;
