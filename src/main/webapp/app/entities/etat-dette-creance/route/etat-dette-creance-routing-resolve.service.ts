import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEtatDetteCreance } from '../etat-dette-creance.model';
import { EtatDetteCreanceService } from '../service/etat-dette-creance.service';

const etatDetteCreanceResolve = (route: ActivatedRouteSnapshot): Observable<null | IEtatDetteCreance> => {
  const id = route.params.id;
  if (id) {
    return inject(EtatDetteCreanceService)
      .find(id)
      .pipe(
        mergeMap((etatDetteCreance: HttpResponse<IEtatDetteCreance>) => {
          if (etatDetteCreance.body) {
            return of(etatDetteCreance.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default etatDetteCreanceResolve;
