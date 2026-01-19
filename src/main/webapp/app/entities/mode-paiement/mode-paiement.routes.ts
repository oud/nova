import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import ModePaiementResolve from './route/mode-paiement-routing-resolve.service';

const modePaiementRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/mode-paiement').then(m => m.ModePaiement),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/mode-paiement-detail').then(m => m.ModePaiementDetail),
    resolve: {
      modePaiement: ModePaiementResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/mode-paiement-update').then(m => m.ModePaiementUpdate),
    resolve: {
      modePaiement: ModePaiementResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/mode-paiement-update').then(m => m.ModePaiementUpdate),
    resolve: {
      modePaiement: ModePaiementResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default modePaiementRoute;
