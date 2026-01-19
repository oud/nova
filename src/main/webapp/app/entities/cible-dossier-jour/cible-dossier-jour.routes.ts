import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import CibleDossierJourResolve from './route/cible-dossier-jour-routing-resolve.service';

const cibleDossierJourRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/cible-dossier-jour').then(m => m.CibleDossierJour),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/cible-dossier-jour-detail').then(m => m.CibleDossierJourDetail),
    resolve: {
      cibleDossierJour: CibleDossierJourResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/cible-dossier-jour-update').then(m => m.CibleDossierJourUpdate),
    resolve: {
      cibleDossierJour: CibleDossierJourResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/cible-dossier-jour-update').then(m => m.CibleDossierJourUpdate),
    resolve: {
      cibleDossierJour: CibleDossierJourResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default cibleDossierJourRoute;
