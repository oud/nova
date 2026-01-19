import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEcheancierMois } from '../echeancier-mois.model';
import { EcheancierMoisService } from '../service/echeancier-mois.service';

const echeancierMoisResolve = (route: ActivatedRouteSnapshot): Observable<null | IEcheancierMois> => {
  const id = route.params.id;
  if (id) {
    return inject(EcheancierMoisService)
      .find(id)
      .pipe(
        mergeMap((echeancierMois: HttpResponse<IEcheancierMois>) => {
          if (echeancierMois.body) {
            return of(echeancierMois.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default echeancierMoisResolve;
