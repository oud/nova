import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMoisCreance } from '../echeancier-mois-creance.model';
import { EcheancierMoisCreanceService } from '../service/echeancier-mois-creance.service';

@Component({
  templateUrl: './echeancier-mois-creance-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EcheancierMoisCreanceDeleteDialog {
  echeancierMoisCreance?: IEcheancierMoisCreance;

  protected echeancierMoisCreanceService = inject(EcheancierMoisCreanceService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.echeancierMoisCreanceService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
