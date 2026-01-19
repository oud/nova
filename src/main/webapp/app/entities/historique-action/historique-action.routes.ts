import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import HistoriqueActionResolve from './route/historique-action-routing-resolve.service';

const historiqueActionRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/historique-action').then(m => m.HistoriqueAction),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/historique-action-detail').then(m => m.HistoriqueActionDetail),
    resolve: {
      historiqueAction: HistoriqueActionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/historique-action-update').then(m => m.HistoriqueActionUpdate),
    resolve: {
      historiqueAction: HistoriqueActionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/historique-action-update').then(m => m.HistoriqueActionUpdate),
    resolve: {
      historiqueAction: HistoriqueActionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default historiqueActionRoute;
