import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import TitreExecutoireResolve from './route/titre-executoire-routing-resolve.service';

const titreExecutoireRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/titre-executoire').then(m => m.TitreExecutoire),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/titre-executoire-detail').then(m => m.TitreExecutoireDetail),
    resolve: {
      titreExecutoire: TitreExecutoireResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/titre-executoire-update').then(m => m.TitreExecutoireUpdate),
    resolve: {
      titreExecutoire: TitreExecutoireResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/titre-executoire-update').then(m => m.TitreExecutoireUpdate),
    resolve: {
      titreExecutoire: TitreExecutoireResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default titreExecutoireRoute;
