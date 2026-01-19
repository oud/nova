import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMois } from '../echeancier-mois.model';

@Component({
  selector: 'jhi-echeancier-mois-detail',
  templateUrl: './echeancier-mois-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class EcheancierMoisDetail {
  echeancierMois = input<IEcheancierMois | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
