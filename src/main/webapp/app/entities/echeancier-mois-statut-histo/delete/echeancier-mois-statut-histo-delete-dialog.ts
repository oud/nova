import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';
import { EcheancierMoisStatutHistoService } from '../service/echeancier-mois-statut-histo.service';

@Component({
  templateUrl: './echeancier-mois-statut-histo-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EcheancierMoisStatutHistoDeleteDialog {
  echeancierMoisStatutHisto?: IEcheancierMoisStatutHisto;

  protected echeancierMoisStatutHistoService = inject(EcheancierMoisStatutHistoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.echeancierMoisStatutHistoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
