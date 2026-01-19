import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IHistoriqueAction, NewHistoriqueAction } from '../historique-action.model';

export type PartialUpdateHistoriqueAction = Partial<IHistoriqueAction> & Pick<IHistoriqueAction, 'id'>;

export type EntityResponseType = HttpResponse<IHistoriqueAction>;
export type EntityArrayResponseType = HttpResponse<IHistoriqueAction[]>;

@Injectable({ providedIn: 'root' })
export class HistoriqueActionService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/historique-actions');

  create(historiqueAction: NewHistoriqueAction): Observable<EntityResponseType> {
    return this.http.post<IHistoriqueAction>(this.resourceUrl, historiqueAction, { observe: 'response' });
  }

  update(historiqueAction: IHistoriqueAction): Observable<EntityResponseType> {
    return this.http.put<IHistoriqueAction>(
      `${this.resourceUrl}/${encodeURIComponent(this.getHistoriqueActionIdentifier(historiqueAction))}`,
      historiqueAction,
      { observe: 'response' },
    );
  }

  partialUpdate(historiqueAction: PartialUpdateHistoriqueAction): Observable<EntityResponseType> {
    return this.http.patch<IHistoriqueAction>(
      `${this.resourceUrl}/${encodeURIComponent(this.getHistoriqueActionIdentifier(historiqueAction))}`,
      historiqueAction,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IHistoriqueAction>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IHistoriqueAction[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getHistoriqueActionIdentifier(historiqueAction: Pick<IHistoriqueAction, 'id'>): number {
    return historiqueAction.id;
  }

  compareHistoriqueAction(o1: Pick<IHistoriqueAction, 'id'> | null, o2: Pick<IHistoriqueAction, 'id'> | null): boolean {
    return o1 && o2 ? this.getHistoriqueActionIdentifier(o1) === this.getHistoriqueActionIdentifier(o2) : o1 === o2;
  }

  addHistoriqueActionToCollectionIfMissing<Type extends Pick<IHistoriqueAction, 'id'>>(
    historiqueActionCollection: Type[],
    ...historiqueActionsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const historiqueActions: Type[] = historiqueActionsToCheck.filter(isPresent);
    if (historiqueActions.length > 0) {
      const historiqueActionCollectionIdentifiers = historiqueActionCollection.map(historiqueActionItem =>
        this.getHistoriqueActionIdentifier(historiqueActionItem),
      );
      const historiqueActionsToAdd = historiqueActions.filter(historiqueActionItem => {
        const historiqueActionIdentifier = this.getHistoriqueActionIdentifier(historiqueActionItem);
        if (historiqueActionCollectionIdentifiers.includes(historiqueActionIdentifier)) {
          return false;
        }
        historiqueActionCollectionIdentifiers.push(historiqueActionIdentifier);
        return true;
      });
      return [...historiqueActionsToAdd, ...historiqueActionCollection];
    }
    return historiqueActionCollection;
  }
}
