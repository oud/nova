import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IProcedure } from '../procedure.model';
import { ProcedureService } from '../service/procedure.service';

@Component({
  templateUrl: './procedure-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class ProcedureDeleteDialog {
  procedure?: IProcedure;

  protected procedureService = inject(ProcedureService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.procedureService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
