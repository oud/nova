import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IInfosBancairesHisto } from '../infos-bancaires-histo.model';

@Component({
  selector: 'jhi-infos-bancaires-histo-detail',
  templateUrl: './infos-bancaires-histo-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class InfosBancairesHistoDetail {
  infosBancairesHisto = input<IInfosBancairesHisto | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
