import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';

@Component({
  selector: 'jhi-echeancier-mois-statut-histo-detail',
  templateUrl: './echeancier-mois-statut-histo-detail.html',
  imports: [SharedModule, RouterLink],
})
export class EcheancierMoisStatutHistoDetail {
  echeancierMoisStatutHisto = input<IEcheancierMoisStatutHisto | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
