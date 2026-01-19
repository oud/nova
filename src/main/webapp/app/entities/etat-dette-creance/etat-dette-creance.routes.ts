import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import EtatDetteCreanceResolve from './route/etat-dette-creance-routing-resolve.service';

const etatDetteCreanceRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/etat-dette-creance').then(m => m.EtatDetteCreance),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/etat-dette-creance-detail').then(m => m.EtatDetteCreanceDetail),
    resolve: {
      etatDetteCreance: EtatDetteCreanceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/etat-dette-creance-update').then(m => m.EtatDetteCreanceUpdate),
    resolve: {
      etatDetteCreance: EtatDetteCreanceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/etat-dette-creance-update').then(m => m.EtatDetteCreanceUpdate),
    resolve: {
      etatDetteCreance: EtatDetteCreanceResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default etatDetteCreanceRoute;
