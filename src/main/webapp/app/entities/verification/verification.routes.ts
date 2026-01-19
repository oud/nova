import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import VerificationResolve from './route/verification-routing-resolve.service';

const verificationRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/verification').then(m => m.Verification),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/verification-detail').then(m => m.VerificationDetail),
    resolve: {
      verification: VerificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/verification-update').then(m => m.VerificationUpdate),
    resolve: {
      verification: VerificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/verification-update').then(m => m.VerificationUpdate),
    resolve: {
      verification: VerificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default verificationRoute;
