import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IBeneficiaire } from '../beneficiaire.model';

@Component({
  selector: 'jhi-beneficiaire-detail',
  templateUrl: './beneficiaire-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class BeneficiaireDetail {
  beneficiaire = input<IBeneficiaire | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
