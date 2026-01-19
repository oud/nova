import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import StatutProcedureResolve from './route/statut-procedure-routing-resolve.service';

const statutProcedureRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/statut-procedure').then(m => m.StatutProcedure),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/statut-procedure-detail').then(m => m.StatutProcedureDetail),
    resolve: {
      statutProcedure: StatutProcedureResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/statut-procedure-update').then(m => m.StatutProcedureUpdate),
    resolve: {
      statutProcedure: StatutProcedureResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/statut-procedure-update').then(m => m.StatutProcedureUpdate),
    resolve: {
      statutProcedure: StatutProcedureResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default statutProcedureRoute;
