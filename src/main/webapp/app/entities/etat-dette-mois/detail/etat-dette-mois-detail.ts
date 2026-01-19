import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IEtatDetteMois } from '../etat-dette-mois.model';

@Component({
  selector: 'jhi-etat-dette-mois-detail',
  templateUrl: './etat-dette-mois-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class EtatDetteMoisDetail {
  etatDetteMois = input<IEtatDetteMois | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
