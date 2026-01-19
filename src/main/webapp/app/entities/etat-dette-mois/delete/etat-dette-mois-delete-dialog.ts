import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEtatDetteMois } from '../etat-dette-mois.model';
import { EtatDetteMoisService } from '../service/etat-dette-mois.service';

@Component({
  templateUrl: './etat-dette-mois-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EtatDetteMoisDeleteDialog {
  etatDetteMois?: IEtatDetteMois;

  protected etatDetteMoisService = inject(EtatDetteMoisService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.etatDetteMoisService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
