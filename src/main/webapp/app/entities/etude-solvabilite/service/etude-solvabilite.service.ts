import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IEtudeSolvabilite, NewEtudeSolvabilite } from '../etude-solvabilite.model';

export type PartialUpdateEtudeSolvabilite = Partial<IEtudeSolvabilite> & Pick<IEtudeSolvabilite, 'id'>;

export type EntityResponseType = HttpResponse<IEtudeSolvabilite>;
export type EntityArrayResponseType = HttpResponse<IEtudeSolvabilite[]>;

@Injectable({ providedIn: 'root' })
export class EtudeSolvabiliteService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/etude-solvabilites');

  create(etudeSolvabilite: NewEtudeSolvabilite): Observable<EntityResponseType> {
    return this.http.post<IEtudeSolvabilite>(this.resourceUrl, etudeSolvabilite, { observe: 'response' });
  }

  update(etudeSolvabilite: IEtudeSolvabilite): Observable<EntityResponseType> {
    return this.http.put<IEtudeSolvabilite>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEtudeSolvabiliteIdentifier(etudeSolvabilite))}`,
      etudeSolvabilite,
      { observe: 'response' },
    );
  }

  partialUpdate(etudeSolvabilite: PartialUpdateEtudeSolvabilite): Observable<EntityResponseType> {
    return this.http.patch<IEtudeSolvabilite>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEtudeSolvabiliteIdentifier(etudeSolvabilite))}`,
      etudeSolvabilite,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IEtudeSolvabilite>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IEtudeSolvabilite[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getEtudeSolvabiliteIdentifier(etudeSolvabilite: Pick<IEtudeSolvabilite, 'id'>): number {
    return etudeSolvabilite.id;
  }

  compareEtudeSolvabilite(o1: Pick<IEtudeSolvabilite, 'id'> | null, o2: Pick<IEtudeSolvabilite, 'id'> | null): boolean {
    return o1 && o2 ? this.getEtudeSolvabiliteIdentifier(o1) === this.getEtudeSolvabiliteIdentifier(o2) : o1 === o2;
  }

  addEtudeSolvabiliteToCollectionIfMissing<Type extends Pick<IEtudeSolvabilite, 'id'>>(
    etudeSolvabiliteCollection: Type[],
    ...etudeSolvabilitesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const etudeSolvabilites: Type[] = etudeSolvabilitesToCheck.filter(isPresent);
    if (etudeSolvabilites.length > 0) {
      const etudeSolvabiliteCollectionIdentifiers = etudeSolvabiliteCollection.map(etudeSolvabiliteItem =>
        this.getEtudeSolvabiliteIdentifier(etudeSolvabiliteItem),
      );
      const etudeSolvabilitesToAdd = etudeSolvabilites.filter(etudeSolvabiliteItem => {
        const etudeSolvabiliteIdentifier = this.getEtudeSolvabiliteIdentifier(etudeSolvabiliteItem);
        if (etudeSolvabiliteCollectionIdentifiers.includes(etudeSolvabiliteIdentifier)) {
          return false;
        }
        etudeSolvabiliteCollectionIdentifiers.push(etudeSolvabiliteIdentifier);
        return true;
      });
      return [...etudeSolvabilitesToAdd, ...etudeSolvabiliteCollection];
    }
    return etudeSolvabiliteCollection;
  }
}
