import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IPenalite } from '../penalite.model';
import { PenaliteService } from '../service/penalite.service';

const penaliteResolve = (route: ActivatedRouteSnapshot): Observable<null | IPenalite> => {
  const id = route.params.id;
  if (id) {
    return inject(PenaliteService)
      .find(id)
      .pipe(
        mergeMap((penalite: HttpResponse<IPenalite>) => {
          if (penalite.body) {
            return of(penalite.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default penaliteResolve;
