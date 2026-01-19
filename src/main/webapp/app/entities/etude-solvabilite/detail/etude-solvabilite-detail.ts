import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IEtudeSolvabilite } from '../etude-solvabilite.model';

@Component({
  selector: 'jhi-etude-solvabilite-detail',
  templateUrl: './etude-solvabilite-detail.html',
  imports: [SharedModule, RouterLink],
})
export class EtudeSolvabiliteDetail {
  etudeSolvabilite = input<IEtudeSolvabilite | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
