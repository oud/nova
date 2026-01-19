import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IHistoriqueAction } from '../historique-action.model';
import { HistoriqueActionService } from '../service/historique-action.service';

const historiqueActionResolve = (route: ActivatedRouteSnapshot): Observable<null | IHistoriqueAction> => {
  const id = route.params.id;
  if (id) {
    return inject(HistoriqueActionService)
      .find(id)
      .pipe(
        mergeMap((historiqueAction: HttpResponse<IHistoriqueAction>) => {
          if (historiqueAction.body) {
            return of(historiqueAction.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default historiqueActionResolve;
