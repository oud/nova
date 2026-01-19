import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEtatDetteMois } from '../etat-dette-mois.model';
import { EtatDetteMoisService } from '../service/etat-dette-mois.service';

const etatDetteMoisResolve = (route: ActivatedRouteSnapshot): Observable<null | IEtatDetteMois> => {
  const id = route.params.id;
  if (id) {
    return inject(EtatDetteMoisService)
      .find(id)
      .pipe(
        mergeMap((etatDetteMois: HttpResponse<IEtatDetteMois>) => {
          if (etatDetteMois.body) {
            return of(etatDetteMois.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default etatDetteMoisResolve;
