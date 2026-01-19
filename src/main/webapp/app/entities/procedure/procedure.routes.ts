import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import ProcedureResolve from './route/procedure-routing-resolve.service';

const procedureRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/procedure').then(m => m.Procedure),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/procedure-detail').then(m => m.ProcedureDetail),
    resolve: {
      procedure: ProcedureResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/procedure-update').then(m => m.ProcedureUpdate),
    resolve: {
      procedure: ProcedureResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/procedure-update').then(m => m.ProcedureUpdate),
    resolve: {
      procedure: ProcedureResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default procedureRoute;
