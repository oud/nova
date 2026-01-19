import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { StatutProcedureService } from '../service/statut-procedure.service';
import { IStatutProcedure } from '../statut-procedure.model';

const statutProcedureResolve = (route: ActivatedRouteSnapshot): Observable<null | IStatutProcedure> => {
  const id = route.params.id;
  if (id) {
    return inject(StatutProcedureService)
      .find(id)
      .pipe(
        mergeMap((statutProcedure: HttpResponse<IStatutProcedure>) => {
          if (statutProcedure.body) {
            return of(statutProcedure.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default statutProcedureResolve;
