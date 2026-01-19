import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import EcheancierResolve from './route/echeancier-routing-resolve.service';

const echeancierRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/echeancier').then(m => m.Echeancier),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/echeancier-detail').then(m => m.EcheancierDetail),
    resolve: {
      echeancier: EcheancierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/echeancier-update').then(m => m.EcheancierUpdate),
    resolve: {
      echeancier: EcheancierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/echeancier-update').then(m => m.EcheancierUpdate),
    resolve: {
      echeancier: EcheancierResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default echeancierRoute;
