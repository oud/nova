import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEtudeSolvabilite } from '../etude-solvabilite.model';
import { EtudeSolvabiliteService } from '../service/etude-solvabilite.service';

const etudeSolvabiliteResolve = (route: ActivatedRouteSnapshot): Observable<null | IEtudeSolvabilite> => {
  const id = route.params.id;
  if (id) {
    return inject(EtudeSolvabiliteService)
      .find(id)
      .pipe(
        mergeMap((etudeSolvabilite: HttpResponse<IEtudeSolvabilite>) => {
          if (etudeSolvabilite.body) {
            return of(etudeSolvabilite.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default etudeSolvabiliteResolve;
