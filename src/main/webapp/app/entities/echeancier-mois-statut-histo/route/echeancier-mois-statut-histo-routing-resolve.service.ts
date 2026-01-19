import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';
import { EcheancierMoisStatutHistoService } from '../service/echeancier-mois-statut-histo.service';

const echeancierMoisStatutHistoResolve = (route: ActivatedRouteSnapshot): Observable<null | IEcheancierMoisStatutHisto> => {
  const id = route.params.id;
  if (id) {
    return inject(EcheancierMoisStatutHistoService)
      .find(id)
      .pipe(
        mergeMap((echeancierMoisStatutHisto: HttpResponse<IEcheancierMoisStatutHisto>) => {
          if (echeancierMoisStatutHisto.body) {
            return of(echeancierMoisStatutHisto.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default echeancierMoisStatutHistoResolve;
