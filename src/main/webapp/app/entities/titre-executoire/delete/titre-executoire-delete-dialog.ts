import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { TitreExecutoireService } from '../service/titre-executoire.service';
import { ITitreExecutoire } from '../titre-executoire.model';

@Component({
  templateUrl: './titre-executoire-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class TitreExecutoireDeleteDialog {
  titreExecutoire?: ITitreExecutoire;

  protected titreExecutoireService = inject(TitreExecutoireService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.titreExecutoireService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
