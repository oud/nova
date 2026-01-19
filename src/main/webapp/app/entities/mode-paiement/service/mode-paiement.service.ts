import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IModePaiement, NewModePaiement } from '../mode-paiement.model';

export type PartialUpdateModePaiement = Partial<IModePaiement> & Pick<IModePaiement, 'id'>;

type RestOf<T extends IModePaiement | NewModePaiement> = Omit<T, 'dateEffet'> & {
  dateEffet?: string | null;
};

export type RestModePaiement = RestOf<IModePaiement>;

export type NewRestModePaiement = RestOf<NewModePaiement>;

export type PartialUpdateRestModePaiement = RestOf<PartialUpdateModePaiement>;

export type EntityResponseType = HttpResponse<IModePaiement>;
export type EntityArrayResponseType = HttpResponse<IModePaiement[]>;

@Injectable({ providedIn: 'root' })
export class ModePaiementService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/mode-paiements');

  create(modePaiement: NewModePaiement): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(modePaiement);
    return this.http
      .post<RestModePaiement>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(modePaiement: IModePaiement): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(modePaiement);
    return this.http
      .put<RestModePaiement>(`${this.resourceUrl}/${encodeURIComponent(this.getModePaiementIdentifier(modePaiement))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(modePaiement: PartialUpdateModePaiement): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(modePaiement);
    return this.http
      .patch<RestModePaiement>(`${this.resourceUrl}/${encodeURIComponent(this.getModePaiementIdentifier(modePaiement))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestModePaiement>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestModePaiement[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getModePaiementIdentifier(modePaiement: Pick<IModePaiement, 'id'>): number {
    return modePaiement.id;
  }

  compareModePaiement(o1: Pick<IModePaiement, 'id'> | null, o2: Pick<IModePaiement, 'id'> | null): boolean {
    return o1 && o2 ? this.getModePaiementIdentifier(o1) === this.getModePaiementIdentifier(o2) : o1 === o2;
  }

  addModePaiementToCollectionIfMissing<Type extends Pick<IModePaiement, 'id'>>(
    modePaiementCollection: Type[],
    ...modePaiementsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const modePaiements: Type[] = modePaiementsToCheck.filter(isPresent);
    if (modePaiements.length > 0) {
      const modePaiementCollectionIdentifiers = modePaiementCollection.map(modePaiementItem =>
        this.getModePaiementIdentifier(modePaiementItem),
      );
      const modePaiementsToAdd = modePaiements.filter(modePaiementItem => {
        const modePaiementIdentifier = this.getModePaiementIdentifier(modePaiementItem);
        if (modePaiementCollectionIdentifiers.includes(modePaiementIdentifier)) {
          return false;
        }
        modePaiementCollectionIdentifiers.push(modePaiementIdentifier);
        return true;
      });
      return [...modePaiementsToAdd, ...modePaiementCollection];
    }
    return modePaiementCollection;
  }

  protected convertDateFromClient<T extends IModePaiement | NewModePaiement | PartialUpdateModePaiement>(modePaiement: T): RestOf<T> {
    return {
      ...modePaiement,
      dateEffet: modePaiement.dateEffet?.format(DATE_FORMAT) ?? null,
    };
  }

  protected convertDateFromServer(restModePaiement: RestModePaiement): IModePaiement {
    return {
      ...restModePaiement,
      dateEffet: restModePaiement.dateEffet ? dayjs(restModePaiement.dateEffet) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestModePaiement>): HttpResponse<IModePaiement> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestModePaiement[]>): HttpResponse<IModePaiement[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
