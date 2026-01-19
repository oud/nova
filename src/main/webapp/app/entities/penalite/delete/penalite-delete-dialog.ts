import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IPenalite } from '../penalite.model';
import { PenaliteService } from '../service/penalite.service';

@Component({
  templateUrl: './penalite-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class PenaliteDeleteDialog {
  penalite?: IPenalite;

  protected penaliteService = inject(PenaliteService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.penaliteService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
