import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IEcheancierMoisStatutHisto, NewEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';

export type PartialUpdateEcheancierMoisStatutHisto = Partial<IEcheancierMoisStatutHisto> & Pick<IEcheancierMoisStatutHisto, 'id'>;

export type EntityResponseType = HttpResponse<IEcheancierMoisStatutHisto>;
export type EntityArrayResponseType = HttpResponse<IEcheancierMoisStatutHisto[]>;

@Injectable({ providedIn: 'root' })
export class EcheancierMoisStatutHistoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/echeancier-mois-statut-histos');

  create(echeancierMoisStatutHisto: NewEcheancierMoisStatutHisto): Observable<EntityResponseType> {
    return this.http.post<IEcheancierMoisStatutHisto>(this.resourceUrl, echeancierMoisStatutHisto, { observe: 'response' });
  }

  update(echeancierMoisStatutHisto: IEcheancierMoisStatutHisto): Observable<EntityResponseType> {
    return this.http.put<IEcheancierMoisStatutHisto>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEcheancierMoisStatutHistoIdentifier(echeancierMoisStatutHisto))}`,
      echeancierMoisStatutHisto,
      { observe: 'response' },
    );
  }

  partialUpdate(echeancierMoisStatutHisto: PartialUpdateEcheancierMoisStatutHisto): Observable<EntityResponseType> {
    return this.http.patch<IEcheancierMoisStatutHisto>(
      `${this.resourceUrl}/${encodeURIComponent(this.getEcheancierMoisStatutHistoIdentifier(echeancierMoisStatutHisto))}`,
      echeancierMoisStatutHisto,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IEcheancierMoisStatutHisto>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IEcheancierMoisStatutHisto[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getEcheancierMoisStatutHistoIdentifier(echeancierMoisStatutHisto: Pick<IEcheancierMoisStatutHisto, 'id'>): number {
    return echeancierMoisStatutHisto.id;
  }

  compareEcheancierMoisStatutHisto(
    o1: Pick<IEcheancierMoisStatutHisto, 'id'> | null,
    o2: Pick<IEcheancierMoisStatutHisto, 'id'> | null,
  ): boolean {
    return o1 && o2 ? this.getEcheancierMoisStatutHistoIdentifier(o1) === this.getEcheancierMoisStatutHistoIdentifier(o2) : o1 === o2;
  }

  addEcheancierMoisStatutHistoToCollectionIfMissing<Type extends Pick<IEcheancierMoisStatutHisto, 'id'>>(
    echeancierMoisStatutHistoCollection: Type[],
    ...echeancierMoisStatutHistosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const echeancierMoisStatutHistos: Type[] = echeancierMoisStatutHistosToCheck.filter(isPresent);
    if (echeancierMoisStatutHistos.length > 0) {
      const echeancierMoisStatutHistoCollectionIdentifiers = echeancierMoisStatutHistoCollection.map(echeancierMoisStatutHistoItem =>
        this.getEcheancierMoisStatutHistoIdentifier(echeancierMoisStatutHistoItem),
      );
      const echeancierMoisStatutHistosToAdd = echeancierMoisStatutHistos.filter(echeancierMoisStatutHistoItem => {
        const echeancierMoisStatutHistoIdentifier = this.getEcheancierMoisStatutHistoIdentifier(echeancierMoisStatutHistoItem);
        if (echeancierMoisStatutHistoCollectionIdentifiers.includes(echeancierMoisStatutHistoIdentifier)) {
          return false;
        }
        echeancierMoisStatutHistoCollectionIdentifiers.push(echeancierMoisStatutHistoIdentifier);
        return true;
      });
      return [...echeancierMoisStatutHistosToAdd, ...echeancierMoisStatutHistoCollection];
    }
    return echeancierMoisStatutHistoCollection;
  }
}
