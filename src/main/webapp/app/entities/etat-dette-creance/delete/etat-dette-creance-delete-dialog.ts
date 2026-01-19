import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEtatDetteCreance } from '../etat-dette-creance.model';
import { EtatDetteCreanceService } from '../service/etat-dette-creance.service';

@Component({
  templateUrl: './etat-dette-creance-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EtatDetteCreanceDeleteDialog {
  etatDetteCreance?: IEtatDetteCreance;

  protected etatDetteCreanceService = inject(EtatDetteCreanceService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.etatDetteCreanceService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
