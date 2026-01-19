import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IInfosBancairesHisto } from '../infos-bancaires-histo.model';
import { InfosBancairesHistoService } from '../service/infos-bancaires-histo.service';

const infosBancairesHistoResolve = (route: ActivatedRouteSnapshot): Observable<null | IInfosBancairesHisto> => {
  const id = route.params.id;
  if (id) {
    return inject(InfosBancairesHistoService)
      .find(id)
      .pipe(
        mergeMap((infosBancairesHisto: HttpResponse<IInfosBancairesHisto>) => {
          if (infosBancairesHisto.body) {
            return of(infosBancairesHisto.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default infosBancairesHistoResolve;
