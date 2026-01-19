import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { TitreExecutoireService } from '../service/titre-executoire.service';
import { ITitreExecutoire } from '../titre-executoire.model';

const titreExecutoireResolve = (route: ActivatedRouteSnapshot): Observable<null | ITitreExecutoire> => {
  const id = route.params.id;
  if (id) {
    return inject(TitreExecutoireService)
      .find(id)
      .pipe(
        mergeMap((titreExecutoire: HttpResponse<ITitreExecutoire>) => {
          if (titreExecutoire.body) {
            return of(titreExecutoire.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default titreExecutoireResolve;
