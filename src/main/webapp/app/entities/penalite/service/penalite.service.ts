import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IPenalite, NewPenalite } from '../penalite.model';

export type PartialUpdatePenalite = Partial<IPenalite> & Pick<IPenalite, 'id'>;

type RestOf<T extends IPenalite | NewPenalite> = Omit<
  T,
  'dtPenalite' | 'dtLimite' | 'dtRecours' | 'dtDecisionRemise' | 'dtAnnulation' | 'dtAnnulationRemise'
> & {
  dtPenalite?: string | null;
  dtLimite?: string | null;
  dtRecours?: string | null;
  dtDecisionRemise?: string | null;
  dtAnnulation?: string | null;
  dtAnnulationRemise?: string | null;
};

export type RestPenalite = RestOf<IPenalite>;

export type NewRestPenalite = RestOf<NewPenalite>;

export type PartialUpdateRestPenalite = RestOf<PartialUpdatePenalite>;

export type EntityResponseType = HttpResponse<IPenalite>;
export type EntityArrayResponseType = HttpResponse<IPenalite[]>;

@Injectable({ providedIn: 'root' })
export class PenaliteService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/penalites');

  create(penalite: NewPenalite): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(penalite);
    return this.http
      .post<RestPenalite>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(penalite: IPenalite): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(penalite);
    return this.http
      .put<RestPenalite>(`${this.resourceUrl}/${encodeURIComponent(this.getPenaliteIdentifier(penalite))}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(penalite: PartialUpdatePenalite): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(penalite);
    return this.http
      .patch<RestPenalite>(`${this.resourceUrl}/${encodeURIComponent(this.getPenaliteIdentifier(penalite))}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestPenalite>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestPenalite[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getPenaliteIdentifier(penalite: Pick<IPenalite, 'id'>): number {
    return penalite.id;
  }

  comparePenalite(o1: Pick<IPenalite, 'id'> | null, o2: Pick<IPenalite, 'id'> | null): boolean {
    return o1 && o2 ? this.getPenaliteIdentifier(o1) === this.getPenaliteIdentifier(o2) : o1 === o2;
  }

  addPenaliteToCollectionIfMissing<Type extends Pick<IPenalite, 'id'>>(
    penaliteCollection: Type[],
    ...penalitesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const penalites: Type[] = penalitesToCheck.filter(isPresent);
    if (penalites.length > 0) {
      const penaliteCollectionIdentifiers = penaliteCollection.map(penaliteItem => this.getPenaliteIdentifier(penaliteItem));
      const penalitesToAdd = penalites.filter(penaliteItem => {
        const penaliteIdentifier = this.getPenaliteIdentifier(penaliteItem);
        if (penaliteCollectionIdentifiers.includes(penaliteIdentifier)) {
          return false;
        }
        penaliteCollectionIdentifiers.push(penaliteIdentifier);
        return true;
      });
      return [...penalitesToAdd, ...penaliteCollection];
    }
    return penaliteCollection;
  }

  protected convertDateFromClient<T extends IPenalite | NewPenalite | PartialUpdatePenalite>(penalite: T): RestOf<T> {
    return {
      ...penalite,
      dtPenalite: penalite.dtPenalite?.format(DATE_FORMAT) ?? null,
      dtLimite: penalite.dtLimite?.format(DATE_FORMAT) ?? null,
      dtRecours: penalite.dtRecours?.format(DATE_FORMAT) ?? null,
      dtDecisionRemise: penalite.dtDecisionRemise?.format(DATE_FORMAT) ?? null,
      dtAnnulation: penalite.dtAnnulation?.format(DATE_FORMAT) ?? null,
      dtAnnulationRemise: penalite.dtAnnulationRemise?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restPenalite: RestPenalite): IPenalite {
    return {
      ...restPenalite,
      dtPenalite: restPenalite.dtPenalite ? dayjs(restPenalite.dtPenalite) : undefined,
      dtLimite: restPenalite.dtLimite ? dayjs(restPenalite.dtLimite) : undefined,
      dtRecours: restPenalite.dtRecours ? dayjs(restPenalite.dtRecours) : undefined,
      dtDecisionRemise: restPenalite.dtDecisionRemise ? dayjs(restPenalite.dtDecisionRemise) : undefined,
      dtAnnulation: restPenalite.dtAnnulation ? dayjs(restPenalite.dtAnnulation) : undefined,
      dtAnnulationRemise: restPenalite.dtAnnulationRemise ? dayjs(restPenalite.dtAnnulationRemise) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestPenalite>): HttpResponse<IPenalite> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestPenalite[]>): HttpResponse<IPenalite[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
