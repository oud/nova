import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IEtatDetteCreance } from '../etat-dette-creance.model';

@Component({
  selector: 'jhi-etat-dette-creance-detail',
  templateUrl: './etat-dette-creance-detail.html',
  imports: [SharedModule, RouterLink],
})
export class EtatDetteCreanceDetail {
  etatDetteCreance = input<IEtatDetteCreance | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
