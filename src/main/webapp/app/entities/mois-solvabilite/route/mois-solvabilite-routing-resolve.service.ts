import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IMoisSolvabilite } from '../mois-solvabilite.model';
import { MoisSolvabiliteService } from '../service/mois-solvabilite.service';

const moisSolvabiliteResolve = (route: ActivatedRouteSnapshot): Observable<null | IMoisSolvabilite> => {
  const id = route.params.id;
  if (id) {
    return inject(MoisSolvabiliteService)
      .find(id)
      .pipe(
        mergeMap((moisSolvabilite: HttpResponse<IMoisSolvabilite>) => {
          if (moisSolvabilite.body) {
            return of(moisSolvabilite.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default moisSolvabiliteResolve;
