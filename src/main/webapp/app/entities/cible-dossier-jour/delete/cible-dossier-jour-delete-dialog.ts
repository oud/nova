import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { ICibleDossierJour } from '../cible-dossier-jour.model';
import { CibleDossierJourService } from '../service/cible-dossier-jour.service';

@Component({
  templateUrl: './cible-dossier-jour-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class CibleDossierJourDeleteDialog {
  cibleDossierJour?: ICibleDossierJour;

  protected cibleDossierJourService = inject(CibleDossierJourService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.cibleDossierJourService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
