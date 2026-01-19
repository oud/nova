import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import SituationProResolve from './route/situation-pro-routing-resolve.service';

const situationProRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/situation-pro').then(m => m.SituationPro),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/situation-pro-detail').then(m => m.SituationProDetail),
    resolve: {
      situationPro: SituationProResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/situation-pro-update').then(m => m.SituationProUpdate),
    resolve: {
      situationPro: SituationProResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/situation-pro-update').then(m => m.SituationProUpdate),
    resolve: {
      situationPro: SituationProResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default situationProRoute;
