import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import InfosBancairesHistoResolve from './route/infos-bancaires-histo-routing-resolve.service';

const infosBancairesHistoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/infos-bancaires-histo').then(m => m.InfosBancairesHisto),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/infos-bancaires-histo-detail').then(m => m.InfosBancairesHistoDetail),
    resolve: {
      infosBancairesHisto: InfosBancairesHistoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/infos-bancaires-histo-update').then(m => m.InfosBancairesHistoUpdate),
    resolve: {
      infosBancairesHisto: InfosBancairesHistoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/infos-bancaires-histo-update').then(m => m.InfosBancairesHistoUpdate),
    resolve: {
      infosBancairesHisto: InfosBancairesHistoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default infosBancairesHistoRoute;
