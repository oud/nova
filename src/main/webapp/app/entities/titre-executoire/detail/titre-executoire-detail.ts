import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { ITitreExecutoire } from '../titre-executoire.model';

@Component({
  selector: 'jhi-titre-executoire-detail',
  templateUrl: './titre-executoire-detail.html',
  imports: [SharedModule, RouterLink],
})
export class TitreExecutoireDetail {
  titreExecutoire = input<ITitreExecutoire | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
