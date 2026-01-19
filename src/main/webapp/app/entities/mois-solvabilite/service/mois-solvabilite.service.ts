import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IMoisSolvabilite, NewMoisSolvabilite } from '../mois-solvabilite.model';

export type PartialUpdateMoisSolvabilite = Partial<IMoisSolvabilite> & Pick<IMoisSolvabilite, 'id'>;

type RestOf<T extends IMoisSolvabilite | NewMoisSolvabilite> = Omit<T, 'mois'> & {
  mois?: string | null;
};

export type RestMoisSolvabilite = RestOf<IMoisSolvabilite>;

export type NewRestMoisSolvabilite = RestOf<NewMoisSolvabilite>;

export type PartialUpdateRestMoisSolvabilite = RestOf<PartialUpdateMoisSolvabilite>;

export type EntityResponseType = HttpResponse<IMoisSolvabilite>;
export type EntityArrayResponseType = HttpResponse<IMoisSolvabilite[]>;

@Injectable({ providedIn: 'root' })
export class MoisSolvabiliteService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/mois-solvabilites');

  create(moisSolvabilite: NewMoisSolvabilite): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(moisSolvabilite);
    return this.http
      .post<RestMoisSolvabilite>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(moisSolvabilite: IMoisSolvabilite): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(moisSolvabilite);
    return this.http
      .put<RestMoisSolvabilite>(`${this.resourceUrl}/${encodeURIComponent(this.getMoisSolvabiliteIdentifier(moisSolvabilite))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(moisSolvabilite: PartialUpdateMoisSolvabilite): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(moisSolvabilite);
    return this.http
      .patch<RestMoisSolvabilite>(`${this.resourceUrl}/${encodeURIComponent(this.getMoisSolvabiliteIdentifier(moisSolvabilite))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestMoisSolvabilite>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMoisSolvabilite[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getMoisSolvabiliteIdentifier(moisSolvabilite: Pick<IMoisSolvabilite, 'id'>): number {
    return moisSolvabilite.id;
  }

  compareMoisSolvabilite(o1: Pick<IMoisSolvabilite, 'id'> | null, o2: Pick<IMoisSolvabilite, 'id'> | null): boolean {
    return o1 && o2 ? this.getMoisSolvabiliteIdentifier(o1) === this.getMoisSolvabiliteIdentifier(o2) : o1 === o2;
  }

  addMoisSolvabiliteToCollectionIfMissing<Type extends Pick<IMoisSolvabilite, 'id'>>(
    moisSolvabiliteCollection: Type[],
    ...moisSolvabilitesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const moisSolvabilites: Type[] = moisSolvabilitesToCheck.filter(isPresent);
    if (moisSolvabilites.length > 0) {
      const moisSolvabiliteCollectionIdentifiers = moisSolvabiliteCollection.map(moisSolvabiliteItem =>
        this.getMoisSolvabiliteIdentifier(moisSolvabiliteItem),
      );
      const moisSolvabilitesToAdd = moisSolvabilites.filter(moisSolvabiliteItem => {
        const moisSolvabiliteIdentifier = this.getMoisSolvabiliteIdentifier(moisSolvabiliteItem);
        if (moisSolvabiliteCollectionIdentifiers.includes(moisSolvabiliteIdentifier)) {
          return false;
        }
        moisSolvabiliteCollectionIdentifiers.push(moisSolvabiliteIdentifier);
        return true;
      });
      return [...moisSolvabilitesToAdd, ...moisSolvabiliteCollection];
    }
    return moisSolvabiliteCollection;
  }

  protected convertDateFromClient<T extends IMoisSolvabilite | NewMoisSolvabilite | PartialUpdateMoisSolvabilite>(
    moisSolvabilite: T,
  ): RestOf<T> {
    return {
      ...moisSolvabilite,
      mois: moisSolvabilite.mois?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restMoisSolvabilite: RestMoisSolvabilite): IMoisSolvabilite {
    return {
      ...restMoisSolvabilite,
      mois: restMoisSolvabilite.mois ? dayjs(restMoisSolvabilite.mois) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestMoisSolvabilite>): HttpResponse<IMoisSolvabilite> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestMoisSolvabilite[]>): HttpResponse<IMoisSolvabilite[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
