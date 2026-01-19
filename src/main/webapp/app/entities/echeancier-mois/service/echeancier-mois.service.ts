import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IEcheancierMois, NewEcheancierMois } from '../echeancier-mois.model';

export type PartialUpdateEcheancierMois = Partial<IEcheancierMois> & Pick<IEcheancierMois, 'id'>;

type RestOf<T extends IEcheancierMois | NewEcheancierMois> = Omit<T, 'mois'> & {
  mois?: string | null;
};

export type RestEcheancierMois = RestOf<IEcheancierMois>;

export type NewRestEcheancierMois = RestOf<NewEcheancierMois>;

export type PartialUpdateRestEcheancierMois = RestOf<PartialUpdateEcheancierMois>;

export type EntityResponseType = HttpResponse<IEcheancierMois>;
export type EntityArrayResponseType = HttpResponse<IEcheancierMois[]>;

@Injectable({ providedIn: 'root' })
export class EcheancierMoisService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/echeancier-mois');

  create(echeancierMois: NewEcheancierMois): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(echeancierMois);
    return this.http
      .post<RestEcheancierMois>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(echeancierMois: IEcheancierMois): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(echeancierMois);
    return this.http
      .put<RestEcheancierMois>(`${this.resourceUrl}/${encodeURIComponent(this.getEcheancierMoisIdentifier(echeancierMois))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(echeancierMois: PartialUpdateEcheancierMois): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(echeancierMois);
    return this.http
      .patch<RestEcheancierMois>(`${this.resourceUrl}/${encodeURIComponent(this.getEcheancierMoisIdentifier(echeancierMois))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestEcheancierMois>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestEcheancierMois[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getEcheancierMoisIdentifier(echeancierMois: Pick<IEcheancierMois, 'id'>): number {
    return echeancierMois.id;
  }

  compareEcheancierMois(o1: Pick<IEcheancierMois, 'id'> | null, o2: Pick<IEcheancierMois, 'id'> | null): boolean {
    return o1 && o2 ? this.getEcheancierMoisIdentifier(o1) === this.getEcheancierMoisIdentifier(o2) : o1 === o2;
  }

  addEcheancierMoisToCollectionIfMissing<Type extends Pick<IEcheancierMois, 'id'>>(
    echeancierMoisCollection: Type[],
    ...echeancierMoisToCheck: (Type | null | undefined)[]
  ): Type[] {
    const echeancierMois: Type[] = echeancierMoisToCheck.filter(isPresent);
    if (echeancierMois.length > 0) {
      const echeancierMoisCollectionIdentifiers = echeancierMoisCollection.map(echeancierMoisItem =>
        this.getEcheancierMoisIdentifier(echeancierMoisItem),
      );
      const echeancierMoisToAdd = echeancierMois.filter(echeancierMoisItem => {
        const echeancierMoisIdentifier = this.getEcheancierMoisIdentifier(echeancierMoisItem);
        if (echeancierMoisCollectionIdentifiers.includes(echeancierMoisIdentifier)) {
          return false;
        }
        echeancierMoisCollectionIdentifiers.push(echeancierMoisIdentifier);
        return true;
      });
      return [...echeancierMoisToAdd, ...echeancierMoisCollection];
    }
    return echeancierMoisCollection;
  }

  protected convertDateFromClient<T extends IEcheancierMois | NewEcheancierMois | PartialUpdateEcheancierMois>(
    echeancierMois: T,
  ): RestOf<T> {
    return {
      ...echeancierMois,
      mois: echeancierMois.mois?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restEcheancierMois: RestEcheancierMois): IEcheancierMois {
    return {
      ...restEcheancierMois,
      mois: restEcheancierMois.mois ? dayjs(restEcheancierMois.mois) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestEcheancierMois>): HttpResponse<IEcheancierMois> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestEcheancierMois[]>): HttpResponse<IEcheancierMois[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
