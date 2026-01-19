import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import EtatDetteMoisResolve from './route/etat-dette-mois-routing-resolve.service';

const etatDetteMoisRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/etat-dette-mois').then(m => m.EtatDetteMois),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/etat-dette-mois-detail').then(m => m.EtatDetteMoisDetail),
    resolve: {
      etatDetteMois: EtatDetteMoisResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/etat-dette-mois-update').then(m => m.EtatDetteMoisUpdate),
    resolve: {
      etatDetteMois: EtatDetteMoisResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/etat-dette-mois-update').then(m => m.EtatDetteMoisUpdate),
    resolve: {
      etatDetteMois: EtatDetteMoisResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default etatDetteMoisRoute;
