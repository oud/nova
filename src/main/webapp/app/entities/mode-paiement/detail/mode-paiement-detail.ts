import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IModePaiement } from '../mode-paiement.model';

@Component({
  selector: 'jhi-mode-paiement-detail',
  templateUrl: './mode-paiement-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class ModePaiementDetail {
  modePaiement = input<IModePaiement | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
