import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { StatutDossierService } from '../service/statut-dossier.service';
import { IStatutDossier } from '../statut-dossier.model';

@Component({
  templateUrl: './statut-dossier-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class StatutDossierDeleteDialog {
  statutDossier?: IStatutDossier;

  protected statutDossierService = inject(StatutDossierService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.statutDossierService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
