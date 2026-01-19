import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IEtatDetteCreance, NewEtatDetteCreance } from '../etat-dette-creance.model';

export type PartialUpdateEtatDetteCreance = Partial<IEtatDetteCreance> & Pick<IEtatDetteCreance, 'id'>;

export type EntityResponseType = HttpResponse<IEtatDetteCreance>;
export type EntityArrayResponseType = HttpResponse<IEtatDetteCreance[]>;

@Injectable({ providedIn: 'root' })
export class EtatDetteCreanceService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/etat-dette-creances');

  create(etatDetteCreance: NewEtatDetteCreance): Observable<EntityResponseType> {
    return this.http.post<IEtatDetteCreance>(this.resourceUrl, etatDetteCreance, { observe: 'response' });
  }

  update(etatDetteCreance: IEtatDetteCreance): Observable<EntityResponseType> {
    return this.http.put<IEtatDetteCreance>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEtatDetteCreanceIdentifier(etatDetteCreance))}`,
      etatDetteCreance,
      { observe: 'response' },
    );
  }

  partialUpdate(etatDetteCreance: PartialUpdateEtatDetteCreance): Observable<EntityResponseType> {
    return this.http.patch<IEtatDetteCreance>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEtatDetteCreanceIdentifier(etatDetteCreance))}`,
      etatDetteCreance,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IEtatDetteCreance>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IEtatDetteCreance[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getEtatDetteCreanceIdentifier(etatDetteCreance: Pick<IEtatDetteCreance, 'id'>): number {
    return etatDetteCreance.id;
  }

  compareEtatDetteCreance(o1: Pick<IEtatDetteCreance, 'id'> | null, o2: Pick<IEtatDetteCreance, 'id'> | null): boolean {
    return o1 && o2 ? this.getEtatDetteCreanceIdentifier(o1) === this.getEtatDetteCreanceIdentifier(o2) : o1 === o2;
  }

  addEtatDetteCreanceToCollectionIfMissing<Type extends Pick<IEtatDetteCreance, 'id'>>(
    etatDetteCreanceCollection: Type[],
    ...etatDetteCreancesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const etatDetteCreances: Type[] = etatDetteCreancesToCheck.filter(isPresent);
    if (etatDetteCreances.length > 0) {
      const etatDetteCreanceCollectionIdentifiers = etatDetteCreanceCollection.map(etatDetteCreanceItem =>
        this.getEtatDetteCreanceIdentifier(etatDetteCreanceItem),
      );
      const etatDetteCreancesToAdd = etatDetteCreances.filter(etatDetteCreanceItem => {
        const etatDetteCreanceIdentifier = this.getEtatDetteCreanceIdentifier(etatDetteCreanceItem);
        if (etatDetteCreanceCollectionIdentifiers.includes(etatDetteCreanceIdentifier)) {
          return false;
        }
        etatDetteCreanceCollectionIdentifiers.push(etatDetteCreanceIdentifier);
        return true;
      });
      return [...etatDetteCreancesToAdd, ...etatDetteCreanceCollection];
    }
    return etatDetteCreanceCollection;
  }
}
