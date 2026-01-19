import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IEcheancierMoisCreance } from '../echeancier-mois-creance.model';

@Component({
  selector: 'jhi-echeancier-mois-creance-detail',
  templateUrl: './echeancier-mois-creance-detail.html',
  imports: [SharedModule, RouterLink],
})
export class EcheancierMoisCreanceDetail {
  echeancierMoisCreance = input<IEcheancierMoisCreance | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
