import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { ITitreExecutoire, NewTitreExecutoire } from '../titre-executoire.model';

export type PartialUpdateTitreExecutoire = Partial<ITitreExecutoire> & Pick<ITitreExecutoire, 'id'>;

export type EntityResponseType = HttpResponse<ITitreExecutoire>;
export type EntityArrayResponseType = HttpResponse<ITitreExecutoire[]>;

@Injectable({ providedIn: 'root' })
export class TitreExecutoireService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/titre-executoires');

  create(titreExecutoire: NewTitreExecutoire): Observable<EntityResponseType> {
    return this.http.post<ITitreExecutoire>(this.resourceUrl, titreExecutoire, { observe: 'response' });
  }

  update(titreExecutoire: ITitreExecutoire): Observable<EntityResponseType> {
    return this.http.put<ITitreExecutoire>(
      `${this.resourceUrl}/${encodeURIComponent(this.getTitreExecutoireIdentifier(titreExecutoire))}`,
      titreExecutoire,
      { observe: 'response' },
    );
  }

  partialUpdate(titreExecutoire: PartialUpdateTitreExecutoire): Observable<EntityResponseType> {
    return this.http.patch<ITitreExecutoire>(
      `${this.resourceUrl}/${encodeURIComponent(this.getTitreExecutoireIdentifier(titreExecutoire))}`,
      titreExecutoire,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ITitreExecutoire>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ITitreExecutoire[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getTitreExecutoireIdentifier(titreExecutoire: Pick<ITitreExecutoire, 'id'>): number {
    return titreExecutoire.id;
  }

  compareTitreExecutoire(o1: Pick<ITitreExecutoire, 'id'> | null, o2: Pick<ITitreExecutoire, 'id'> | null): boolean {
    return o1 && o2 ? this.getTitreExecutoireIdentifier(o1) === this.getTitreExecutoireIdentifier(o2) : o1 === o2;
  }

  addTitreExecutoireToCollectionIfMissing<Type extends Pick<ITitreExecutoire, 'id'>>(
    titreExecutoireCollection: Type[],
    ...titreExecutoiresToCheck: (Type | null | undefined)[]
  ): Type[] {
    const titreExecutoires: Type[] = titreExecutoiresToCheck.filter(isPresent);
    if (titreExecutoires.length > 0) {
      const titreExecutoireCollectionIdentifiers = titreExecutoireCollection.map(titreExecutoireItem =>
        this.getTitreExecutoireIdentifier(titreExecutoireItem),
      );
      const titreExecutoiresToAdd = titreExecutoires.filter(titreExecutoireItem => {
        const titreExecutoireIdentifier = this.getTitreExecutoireIdentifier(titreExecutoireItem);
        if (titreExecutoireCollectionIdentifiers.includes(titreExecutoireIdentifier)) {
          return false;
        }
        titreExecutoireCollectionIdentifiers.push(titreExecutoireIdentifier);
        return true;
      });
      return [...titreExecutoiresToAdd, ...titreExecutoireCollection];
    }
    return titreExecutoireCollection;
  }
}
