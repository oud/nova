import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IBeneficiaire, NewBeneficiaire } from '../beneficiaire.model';

export type PartialUpdateBeneficiaire = Partial<IBeneficiaire> & Pick<IBeneficiaire, 'id'>;

type RestOf<T extends IBeneficiaire | NewBeneficiaire> = Omit<T, 'dateSortie'> & {
  dateSortie?: string | null;
};

export type RestBeneficiaire = RestOf<IBeneficiaire>;

export type NewRestBeneficiaire = RestOf<NewBeneficiaire>;

export type PartialUpdateRestBeneficiaire = RestOf<PartialUpdateBeneficiaire>;

export type EntityResponseType = HttpResponse<IBeneficiaire>;
export type EntityArrayResponseType = HttpResponse<IBeneficiaire[]>;

@Injectable({ providedIn: 'root' })
export class BeneficiaireService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/beneficiaires');

  create(beneficiaire: NewBeneficiaire): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(beneficiaire);
    return this.http
      .post<RestBeneficiaire>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(beneficiaire: IBeneficiaire): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(beneficiaire);
    return this.http
      .put<RestBeneficiaire>(`${this.resourceUrl}/${encodeURIComponent(this.getBeneficiaireIdentifier(beneficiaire))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(beneficiaire: PartialUpdateBeneficiaire): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(beneficiaire);
    return this.http
      .patch<RestBeneficiaire>(`${this.resourceUrl}/${encodeURIComponent(this.getBeneficiaireIdentifier(beneficiaire))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestBeneficiaire>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestBeneficiaire[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getBeneficiaireIdentifier(beneficiaire: Pick<IBeneficiaire, 'id'>): number {
    return beneficiaire.id;
  }

  compareBeneficiaire(o1: Pick<IBeneficiaire, 'id'> | null, o2: Pick<IBeneficiaire, 'id'> | null): boolean {
    return o1 && o2 ? this.getBeneficiaireIdentifier(o1) === this.getBeneficiaireIdentifier(o2) : o1 === o2;
  }

  addBeneficiaireToCollectionIfMissing<Type extends Pick<IBeneficiaire, 'id'>>(
    beneficiaireCollection: Type[],
    ...beneficiairesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const beneficiaires: Type[] = beneficiairesToCheck.filter(isPresent);
    if (beneficiaires.length > 0) {
      const beneficiaireCollectionIdentifiers = beneficiaireCollection.map(beneficiaireItem =>
        this.getBeneficiaireIdentifier(beneficiaireItem),
      );
      const beneficiairesToAdd = beneficiaires.filter(beneficiaireItem => {
        const beneficiaireIdentifier = this.getBeneficiaireIdentifier(beneficiaireItem);
        if (beneficiaireCollectionIdentifiers.includes(beneficiaireIdentifier)) {
          return false;
        }
        beneficiaireCollectionIdentifiers.push(beneficiaireIdentifier);
        return true;
      });
      return [...beneficiairesToAdd, ...beneficiaireCollection];
    }
    return beneficiaireCollection;
  }

  protected convertDateFromClient<T extends IBeneficiaire | NewBeneficiaire | PartialUpdateBeneficiaire>(beneficiaire: T): RestOf<T> {
    return {
      ...beneficiaire,
      dateSortie: beneficiaire.dateSortie?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restBeneficiaire: RestBeneficiaire): IBeneficiaire {
    return {
      ...restBeneficiaire,
      dateSortie: restBeneficiaire.dateSortie ? dayjs(restBeneficiaire.dateSortie) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestBeneficiaire>): HttpResponse<IBeneficiaire> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestBeneficiaire[]>): HttpResponse<IBeneficiaire[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
