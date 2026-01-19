import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IHistoriqueAction } from '../historique-action.model';

@Component({
  selector: 'jhi-historique-action-detail',
  templateUrl: './historique-action-detail.html',
  imports: [SharedModule, RouterLink],
})
export class HistoriqueActionDetail {
  historiqueAction = input<IHistoriqueAction | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
