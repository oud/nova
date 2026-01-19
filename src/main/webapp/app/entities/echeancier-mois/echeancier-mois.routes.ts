import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import EcheancierMoisResolve from './route/echeancier-mois-routing-resolve.service';

const echeancierMoisRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/echeancier-mois').then(m => m.EcheancierMois),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/echeancier-mois-detail').then(m => m.EcheancierMoisDetail),
    resolve: {
      echeancierMois: EcheancierMoisResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/echeancier-mois-update').then(m => m.EcheancierMoisUpdate),
    resolve: {
      echeancierMois: EcheancierMoisResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/echeancier-mois-update').then(m => m.EcheancierMoisUpdate),
    resolve: {
      echeancierMois: EcheancierMoisResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default echeancierMoisRoute;
