import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IStatutProcedure } from '../statut-procedure.model';

@Component({
  selector: 'jhi-statut-procedure-detail',
  templateUrl: './statut-procedure-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class StatutProcedureDetail {
  statutProcedure = input<IStatutProcedure | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
