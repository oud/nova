import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IStatutProcedure, NewStatutProcedure } from '../statut-procedure.model';

export type PartialUpdateStatutProcedure = Partial<IStatutProcedure> & Pick<IStatutProcedure, 'id'>;

type RestOf<T extends IStatutProcedure | NewStatutProcedure> = Omit<T, 'dateDebut' | 'dateFin'> & {
  dateDebut?: string | null;
  dateFin?: string | null;
};

export type RestStatutProcedure = RestOf<IStatutProcedure>;

export type NewRestStatutProcedure = RestOf<NewStatutProcedure>;

export type PartialUpdateRestStatutProcedure = RestOf<PartialUpdateStatutProcedure>;

export type EntityResponseType = HttpResponse<IStatutProcedure>;
export type EntityArrayResponseType = HttpResponse<IStatutProcedure[]>;

@Injectable({ providedIn: 'root' })
export class StatutProcedureService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/statut-procedures');

  create(statutProcedure: NewStatutProcedure): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(statutProcedure);
    return this.http
      .post<RestStatutProcedure>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(statutProcedure: IStatutProcedure): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(statutProcedure);
    return this.http
      .put<RestStatutProcedure>(`${this.resourceUrl}/${encodeURIComponent(this.getStatutProcedureIdentifier(statutProcedure))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(statutProcedure: PartialUpdateStatutProcedure): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(statutProcedure);
    return this.http
      .patch<RestStatutProcedure>(`${this.resourceUrl}/${encodeURIComponent(this.getStatutProcedureIdentifier(statutProcedure))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestStatutProcedure>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestStatutProcedure[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getStatutProcedureIdentifier(statutProcedure: Pick<IStatutProcedure, 'id'>): number {
    return statutProcedure.id;
  }

  compareStatutProcedure(o1: Pick<IStatutProcedure, 'id'> | null, o2: Pick<IStatutProcedure, 'id'> | null): boolean {
    return o1 && o2 ? this.getStatutProcedureIdentifier(o1) === this.getStatutProcedureIdentifier(o2) : o1 === o2;
  }

  addStatutProcedureToCollectionIfMissing<Type extends Pick<IStatutProcedure, 'id'>>(
    statutProcedureCollection: Type[],
    ...statutProceduresToCheck: (Type | null | undefined)[]
  ): Type[] {
    const statutProcedures: Type[] = statutProceduresToCheck.filter(isPresent);
    if (statutProcedures.length > 0) {
      const statutProcedureCollectionIdentifiers = statutProcedureCollection.map(statutProcedureItem =>
        this.getStatutProcedureIdentifier(statutProcedureItem),
      );
      const statutProceduresToAdd = statutProcedures.filter(statutProcedureItem => {
        const statutProcedureIdentifier = this.getStatutProcedureIdentifier(statutProcedureItem);
        if (statutProcedureCollectionIdentifiers.includes(statutProcedureIdentifier)) {
          return false;
        }
        statutProcedureCollectionIdentifiers.push(statutProcedureIdentifier);
        return true;
      });
      return [...statutProceduresToAdd, ...statutProcedureCollection];
    }
    return statutProcedureCollection;
  }

  protected convertDateFromClient<T extends IStatutProcedure | NewStatutProcedure | PartialUpdateStatutProcedure>(
    statutProcedure: T,
  ): RestOf<T> {
    return {
      ...statutProcedure,
      dateDebut: statutProcedure.dateDebut?.format(DATE_FORMAT) ?? null,
      dateFin: statutProcedure.dateFin?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restStatutProcedure: RestStatutProcedure): IStatutProcedure {
    return {
      ...restStatutProcedure,
      dateDebut: restStatutProcedure.dateDebut ? dayjs(restStatutProcedure.dateDebut) : undefined,
      dateFin: restStatutProcedure.dateFin ? dayjs(restStatutProcedure.dateFin) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestStatutProcedure>): HttpResponse<IStatutProcedure> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestStatutProcedure[]>): HttpResponse<IStatutProcedure[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
