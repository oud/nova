import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import PersonneResolve from './route/personne-routing-resolve.service';

const personneRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/personne').then(m => m.Personne),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/personne-detail').then(m => m.PersonneDetail),
    resolve: {
      personne: PersonneResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/personne-update').then(m => m.PersonneUpdate),
    resolve: {
      personne: PersonneResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/personne-update').then(m => m.PersonneUpdate),
    resolve: {
      personne: PersonneResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default personneRoute;
