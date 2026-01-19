import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMois } from '../echeancier-mois.model';
import { EcheancierMoisService } from '../service/echeancier-mois.service';

@Component({
  templateUrl: './echeancier-mois-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EcheancierMoisDeleteDialog {
  echeancierMois?: IEcheancierMois;

  protected echeancierMoisService = inject(EcheancierMoisService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.echeancierMoisService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
