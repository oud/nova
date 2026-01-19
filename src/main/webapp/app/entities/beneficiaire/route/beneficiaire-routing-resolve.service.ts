import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IBeneficiaire } from '../beneficiaire.model';
import { BeneficiaireService } from '../service/beneficiaire.service';

const beneficiaireResolve = (route: ActivatedRouteSnapshot): Observable<null | IBeneficiaire> => {
  const id = route.params.id;
  if (id) {
    return inject(BeneficiaireService)
      .find(id)
      .pipe(
        mergeMap((beneficiaire: HttpResponse<IBeneficiaire>) => {
          if (beneficiaire.body) {
            return of(beneficiaire.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default beneficiaireResolve;
