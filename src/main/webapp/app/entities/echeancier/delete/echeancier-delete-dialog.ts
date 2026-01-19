import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEcheancier } from '../echeancier.model';
import { EcheancierService } from '../service/echeancier.service';

@Component({
  templateUrl: './echeancier-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EcheancierDeleteDialog {
  echeancier?: IEcheancier;

  protected echeancierService = inject(EcheancierService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.echeancierService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
