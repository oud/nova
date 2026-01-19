import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IEcheancier, NewEcheancier } from '../echeancier.model';

export type PartialUpdateEcheancier = Partial<IEcheancier> & Pick<IEcheancier, 'id'>;

export type EntityResponseType = HttpResponse<IEcheancier>;
export type EntityArrayResponseType = HttpResponse<IEcheancier[]>;

@Injectable({ providedIn: 'root' })
export class EcheancierService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/echeanciers');

  create(echeancier: NewEcheancier): Observable<EntityResponseType> {
    return this.http.post<IEcheancier>(this.resourceUrl, echeancier, { observe: 'response' });
  }

  update(echeancier: IEcheancier): Observable<EntityResponseType> {
    return this.http.put<IEcheancier>(`${this.resourceUrl}/${encodeURIComponent(this.getEcheancierIdentifier(echeancier))}`, echeancier, {
      observe: 'response',
    });
  }

  partialUpdate(echeancier: PartialUpdateEcheancier): Observable<EntityResponseType> {
    return this.http.patch<IEcheancier>(`${this.resourceUrl}/${encodeURIComponent(this.getEcheancierIdentifier(echeancier))}`, echeancier, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IEcheancier>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IEcheancier[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getEcheancierIdentifier(echeancier: Pick<IEcheancier, 'id'>): number {
    return echeancier.id;
  }

  compareEcheancier(o1: Pick<IEcheancier, 'id'> | null, o2: Pick<IEcheancier, 'id'> | null): boolean {
    return o1 && o2 ? this.getEcheancierIdentifier(o1) === this.getEcheancierIdentifier(o2) : o1 === o2;
  }

  addEcheancierToCollectionIfMissing<Type extends Pick<IEcheancier, 'id'>>(
    echeancierCollection: Type[],
    ...echeanciersToCheck: (Type | null | undefined)[]
  ): Type[] {
    const echeanciers: Type[] = echeanciersToCheck.filter(isPresent);
    if (echeanciers.length > 0) {
      const echeancierCollectionIdentifiers = echeancierCollection.map(echeancierItem => this.getEcheancierIdentifier(echeancierItem));
      const echeanciersToAdd = echeanciers.filter(echeancierItem => {
        const echeancierIdentifier = this.getEcheancierIdentifier(echeancierItem);
        if (echeancierCollectionIdentifiers.includes(echeancierIdentifier)) {
          return false;
        }
        echeancierCollectionIdentifiers.push(echeancierIdentifier);
        return true;
      });
      return [...echeanciersToAdd, ...echeancierCollection];
    }
    return echeancierCollection;
  }
}
