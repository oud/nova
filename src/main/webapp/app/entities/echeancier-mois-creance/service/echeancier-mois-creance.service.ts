import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IEcheancierMoisCreance, NewEcheancierMoisCreance } from '../echeancier-mois-creance.model';

export type PartialUpdateEcheancierMoisCreance = Partial<IEcheancierMoisCreance> & Pick<IEcheancierMoisCreance, 'id'>;

export type EntityResponseType = HttpResponse<IEcheancierMoisCreance>;
export type EntityArrayResponseType = HttpResponse<IEcheancierMoisCreance[]>;

@Injectable({ providedIn: 'root' })
export class EcheancierMoisCreanceService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/echeancier-mois-creances');

  create(echeancierMoisCreance: NewEcheancierMoisCreance): Observable<EntityResponseType> {
    return this.http.post<IEcheancierMoisCreance>(this.resourceUrl, echeancierMoisCreance, { observe: 'response' });
  }

  update(echeancierMoisCreance: IEcheancierMoisCreance): Observable<EntityResponseType> {
    return this.http.put<IEcheancierMoisCreance>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEcheancierMoisCreanceIdentifier(echeancierMoisCreance))}`,
      echeancierMoisCreance,
      { observe: 'response' },
    );
  }

  partialUpdate(echeancierMoisCreance: PartialUpdateEcheancierMoisCreance): Observable<EntityResponseType> {
    return this.http.patch<IEcheancierMoisCreance>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEcheancierMoisCreanceIdentifier(echeancierMoisCreance))}`,
      echeancierMoisCreance,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IEcheancierMoisCreance>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IEcheancierMoisCreance[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getEcheancierMoisCreanceIdentifier(echeancierMoisCreance: Pick<IEcheancierMoisCreance, 'id'>): number {
    return echeancierMoisCreance.id;
  }

  compareEcheancierMoisCreance(o1: Pick<IEcheancierMoisCreance, 'id'> | null, o2: Pick<IEcheancierMoisCreance, 'id'> | null): boolean {
    return o1 && o2 ? this.getEcheancierMoisCreanceIdentifier(o1) === this.getEcheancierMoisCreanceIdentifier(o2) : o1 === o2;
  }

  addEcheancierMoisCreanceToCollectionIfMissing<Type extends Pick<IEcheancierMoisCreance, 'id'>>(
    echeancierMoisCreanceCollection: Type[],
    ...echeancierMoisCreancesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const echeancierMoisCreances: Type[] = echeancierMoisCreancesToCheck.filter(isPresent);
    if (echeancierMoisCreances.length > 0) {
      const echeancierMoisCreanceCollectionIdentifiers = echeancierMoisCreanceCollection.map(echeancierMoisCreanceItem =>
        this.getEcheancierMoisCreanceIdentifier(echeancierMoisCreanceItem),
      );
      const echeancierMoisCreancesToAdd = echeancierMoisCreances.filter(echeancierMoisCreanceItem => {
        const echeancierMoisCreanceIdentifier = this.getEcheancierMoisCreanceIdentifier(echeancierMoisCreanceItem);
        if (echeancierMoisCreanceCollectionIdentifiers.includes(echeancierMoisCreanceIdentifier)) {
          return false;
        }
        echeancierMoisCreanceCollectionIdentifiers.push(echeancierMoisCreanceIdentifier);
        return true;
      });
      return [...echeancierMoisCreancesToAdd, ...echeancierMoisCreanceCollection];
    }
    return echeancierMoisCreanceCollection;
  }
}
