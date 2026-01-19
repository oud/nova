import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IPersonne } from '../personne.model';

@Component({
  selector: 'jhi-personne-detail',
  templateUrl: './personne-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class PersonneDetail {
  personne = input<IPersonne | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
