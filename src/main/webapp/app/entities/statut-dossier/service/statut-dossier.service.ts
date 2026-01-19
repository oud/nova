import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IStatutDossier, NewStatutDossier } from '../statut-dossier.model';

export type PartialUpdateStatutDossier = Partial<IStatutDossier> & Pick<IStatutDossier, 'id'>;

export type EntityResponseType = HttpResponse<IStatutDossier>;
export type EntityArrayResponseType = HttpResponse<IStatutDossier[]>;

@Injectable({ providedIn: 'root' })
export class StatutDossierService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/statut-dossiers');

  create(statutDossier: NewStatutDossier): Observable<EntityResponseType> {
    return this.http.post<IStatutDossier>(this.resourceUrl, statutDossier, { observe: 'response' });
  }

  update(statutDossier: IStatutDossier): Observable<EntityResponseType> {
    return this.http.put<IStatutDossier>(
      `${this.resourceUrl}/${encodeURIComponent(this.getStatutDossierIdentifier(statutDossier))}`,
      statutDossier,
      { observe: 'response' },
    );
  }

  partialUpdate(statutDossier: PartialUpdateStatutDossier): Observable<EntityResponseType> {
    return this.http.patch<IStatutDossier>(
      `${this.resourceUrl}/${encodeURIComponent(this.getStatutDossierIdentifier(statutDossier))}`,
      statutDossier,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IStatutDossier>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IStatutDossier[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getStatutDossierIdentifier(statutDossier: Pick<IStatutDossier, 'id'>): number {
    return statutDossier.id;
  }

  compareStatutDossier(o1: Pick<IStatutDossier, 'id'> | null, o2: Pick<IStatutDossier, 'id'> | null): boolean {
    return o1 && o2 ? this.getStatutDossierIdentifier(o1) === this.getStatutDossierIdentifier(o2) : o1 === o2;
  }

  addStatutDossierToCollectionIfMissing<Type extends Pick<IStatutDossier, 'id'>>(
    statutDossierCollection: Type[],
    ...statutDossiersToCheck: (Type | null | undefined)[]
  ): Type[] {
    const statutDossiers: Type[] = statutDossiersToCheck.filter(isPresent);
    if (statutDossiers.length > 0) {
      const statutDossierCollectionIdentifiers = statutDossierCollection.map(statutDossierItem =>
        this.getStatutDossierIdentifier(statutDossierItem),
      );
      const statutDossiersToAdd = statutDossiers.filter(statutDossierItem => {
        const statutDossierIdentifier = this.getStatutDossierIdentifier(statutDossierItem);
        if (statutDossierCollectionIdentifiers.includes(statutDossierIdentifier)) {
          return false;
        }
        statutDossierCollectionIdentifiers.push(statutDossierIdentifier);
        return true;
      });
      return [...statutDossiersToAdd, ...statutDossierCollection];
    }
    return statutDossierCollection;
  }
}
