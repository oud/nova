import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { VerificationService } from '../service/verification.service';
import { IVerification } from '../verification.model';

const verificationResolve = (route: ActivatedRouteSnapshot): Observable<null | IVerification> => {
  const id = route.params.id;
  if (id) {
    return inject(VerificationService)
      .find(id)
      .pipe(
        mergeMap((verification: HttpResponse<IVerification>) => {
          if (verification.body) {
            return of(verification.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default verificationResolve;
