import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEcheancierMoisCreance } from '../echeancier-mois-creance.model';
import { EcheancierMoisCreanceService } from '../service/echeancier-mois-creance.service';

const echeancierMoisCreanceResolve = (route: ActivatedRouteSnapshot): Observable<null | IEcheancierMoisCreance> => {
  const id = route.params.id;
  if (id) {
    return inject(EcheancierMoisCreanceService)
      .find(id)
      .pipe(
        mergeMap((echeancierMoisCreance: HttpResponse<IEcheancierMoisCreance>) => {
          if (echeancierMoisCreance.body) {
            return of(echeancierMoisCreance.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default echeancierMoisCreanceResolve;
