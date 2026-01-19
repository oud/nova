import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IPenalite } from '../penalite.model';

@Component({
  selector: 'jhi-penalite-detail',
  templateUrl: './penalite-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class PenaliteDetail {
  penalite = input<IPenalite | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
