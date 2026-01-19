import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IVerification } from '../verification.model';

@Component({
  selector: 'jhi-verification-detail',
  templateUrl: './verification-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatePipe],
})
export class VerificationDetail {
  verification = input<IVerification | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
