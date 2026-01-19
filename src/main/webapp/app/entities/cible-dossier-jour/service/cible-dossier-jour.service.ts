import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { ICibleDossierJour, NewCibleDossierJour } from '../cible-dossier-jour.model';

export type PartialUpdateCibleDossierJour = Partial<ICibleDossierJour> & Pick<ICibleDossierJour, 'id'>;

export type EntityResponseType = HttpResponse<ICibleDossierJour>;
export type EntityArrayResponseType = HttpResponse<ICibleDossierJour[]>;

@Injectable({ providedIn: 'root' })
export class CibleDossierJourService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/cible-dossier-jours');

  create(cibleDossierJour: NewCibleDossierJour): Observable<EntityResponseType> {
    return this.http.post<ICibleDossierJour>(this.resourceUrl, cibleDossierJour, { observe: 'response' });
  }

  update(cibleDossierJour: ICibleDossierJour): Observable<EntityResponseType> {
    return this.http.put<ICibleDossierJour>(
      `${this.resourceUrl}/${encodeURIComponent(this.getCibleDossierJourIdentifier(cibleDossierJour))}`,
      cibleDossierJour,
      { observe: 'response' },
    );
  }

  partialUpdate(cibleDossierJour: PartialUpdateCibleDossierJour): Observable<EntityResponseType> {
    return this.http.patch<ICibleDossierJour>(
      `${this.resourceUrl}/${encodeURIComponent(this.getCibleDossierJourIdentifier(cibleDossierJour))}`,
      cibleDossierJour,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ICibleDossierJour>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ICibleDossierJour[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getCibleDossierJourIdentifier(cibleDossierJour: Pick<ICibleDossierJour, 'id'>): number {
    return cibleDossierJour.id;
  }

  compareCibleDossierJour(o1: Pick<ICibleDossierJour, 'id'> | null, o2: Pick<ICibleDossierJour, 'id'> | null): boolean {
    return o1 && o2 ? this.getCibleDossierJourIdentifier(o1) === this.getCibleDossierJourIdentifier(o2) : o1 === o2;
  }

  addCibleDossierJourToCollectionIfMissing<Type extends Pick<ICibleDossierJour, 'id'>>(
    cibleDossierJourCollection: Type[],
    ...cibleDossierJoursToCheck: (Type | null | undefined)[]
  ): Type[] {
    const cibleDossierJours: Type[] = cibleDossierJoursToCheck.filter(isPresent);
    if (cibleDossierJours.length > 0) {
      const cibleDossierJourCollectionIdentifiers = cibleDossierJourCollection.map(cibleDossierJourItem =>
        this.getCibleDossierJourIdentifier(cibleDossierJourItem),
      );
      const cibleDossierJoursToAdd = cibleDossierJours.filter(cibleDossierJourItem => {
        const cibleDossierJourIdentifier = this.getCibleDossierJourIdentifier(cibleDossierJourItem);
        if (cibleDossierJourCollectionIdentifiers.includes(cibleDossierJourIdentifier)) {
          return false;
        }
        cibleDossierJourCollectionIdentifiers.push(cibleDossierJourIdentifier);
        return true;
      });
      return [...cibleDossierJoursToAdd, ...cibleDossierJourCollection];
    }
    return cibleDossierJourCollection;
  }
}
