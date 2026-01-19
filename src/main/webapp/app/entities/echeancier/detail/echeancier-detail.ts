import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IEcheancier } from '../echeancier.model';

@Component({
  selector: 'jhi-echeancier-detail',
  templateUrl: './echeancier-detail.html',
  imports: [SharedModule, RouterLink],
})
export class EcheancierDetail {
  echeancier = input<IEcheancier | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
