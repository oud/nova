import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { ISituationPro, NewSituationPro } from '../situation-pro.model';

export type PartialUpdateSituationPro = Partial<ISituationPro> & Pick<ISituationPro, 'id'>;

type RestOf<T extends ISituationPro | NewSituationPro> = Omit<T, 'dateDebut' | 'dateFin'> & {
  dateDebut?: string | null;
  dateFin?: string | null;
};

export type RestSituationPro = RestOf<ISituationPro>;

export type NewRestSituationPro = RestOf<NewSituationPro>;

export type PartialUpdateRestSituationPro = RestOf<PartialUpdateSituationPro>;

export type EntityResponseType = HttpResponse<ISituationPro>;
export type EntityArrayResponseType = HttpResponse<ISituationPro[]>;

@Injectable({ providedIn: 'root' })
export class SituationProService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/situation-pros');

  create(situationPro: NewSituationPro): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(situationPro);
    return this.http
      .post<RestSituationPro>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(situationPro: ISituationPro): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(situationPro);
    return this.http
      .put<RestSituationPro>(`${this.resourceUrl}/${encodeURIComponent(this.getSituationProIdentifier(situationPro))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(situationPro: PartialUpdateSituationPro): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(situationPro);
    return this.http
      .patch<RestSituationPro>(`${this.resourceUrl}/${encodeURIComponent(this.getSituationProIdentifier(situationPro))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestSituationPro>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestSituationPro[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getSituationProIdentifier(situationPro: Pick<ISituationPro, 'id'>): number {
    return situationPro.id;
  }

  compareSituationPro(o1: Pick<ISituationPro, 'id'> | null, o2: Pick<ISituationPro, 'id'> | null): boolean {
    return o1 && o2 ? this.getSituationProIdentifier(o1) === this.getSituationProIdentifier(o2) : o1 === o2;
  }

  addSituationProToCollectionIfMissing<Type extends Pick<ISituationPro, 'id'>>(
    situationProCollection: Type[],
    ...situationProsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const situationPros: Type[] = situationProsToCheck.filter(isPresent);
    if (situationPros.length > 0) {
      const situationProCollectionIdentifiers = situationProCollection.map(situationProItem =>
        this.getSituationProIdentifier(situationProItem),
      );
      const situationProsToAdd = situationPros.filter(situationProItem => {
        const situationProIdentifier = this.getSituationProIdentifier(situationProItem);
        if (situationProCollectionIdentifiers.includes(situationProIdentifier)) {
          return false;
        }
        situationProCollectionIdentifiers.push(situationProIdentifier);
        return true;
      });
      return [...situationProsToAdd, ...situationProCollection];
    }
    return situationProCollection;
  }

  protected convertDateFromClient<T extends ISituationPro | NewSituationPro | PartialUpdateSituationPro>(situationPro: T): RestOf<T> {
    return {
      ...situationPro,
      dateDebut: situationPro.dateDebut?.format(DATE_FORMAT) ?? null,
      dateFin: situationPro.dateFin?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restSituationPro: RestSituationPro): ISituationPro {
    return {
      ...restSituationPro,
      dateDebut: restSituationPro.dateDebut ? dayjs(restSituationPro.dateDebut) : undefined,
      dateFin: restSituationPro.dateFin ? dayjs(restSituationPro.dateFin) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestSituationPro>): HttpResponse<ISituationPro> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestSituationPro[]>): HttpResponse<ISituationPro[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
