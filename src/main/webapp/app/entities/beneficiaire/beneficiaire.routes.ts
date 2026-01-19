import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import BeneficiaireResolve from './route/beneficiaire-routing-resolve.service';

const beneficiaireRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/beneficiaire').then(m => m.Beneficiaire),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/beneficiaire-detail').then(m => m.BeneficiaireDetail),
    resolve: {
      beneficiaire: BeneficiaireResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/beneficiaire-update').then(m => m.BeneficiaireUpdate),
    resolve: {
      beneficiaire: BeneficiaireResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/beneficiaire-update').then(m => m.BeneficiaireUpdate),
    resolve: {
      beneficiaire: BeneficiaireResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default beneficiaireRoute;
