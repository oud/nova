import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import MoisSolvabiliteResolve from './route/mois-solvabilite-routing-resolve.service';

const moisSolvabiliteRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/mois-solvabilite').then(m => m.MoisSolvabilite),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/mois-solvabilite-detail').then(m => m.MoisSolvabiliteDetail),
    resolve: {
      moisSolvabilite: MoisSolvabiliteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/mois-solvabilite-update').then(m => m.MoisSolvabiliteUpdate),
    resolve: {
      moisSolvabilite: MoisSolvabiliteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/mois-solvabilite-update').then(m => m.MoisSolvabiliteUpdate),
    resolve: {
      moisSolvabilite: MoisSolvabiliteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default moisSolvabiliteRoute;
