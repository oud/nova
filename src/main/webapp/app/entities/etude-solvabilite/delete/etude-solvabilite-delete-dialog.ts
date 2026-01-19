import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IEtudeSolvabilite } from '../etude-solvabilite.model';
import { EtudeSolvabiliteService } from '../service/etude-solvabilite.service';

@Component({
  templateUrl: './etude-solvabilite-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class EtudeSolvabiliteDeleteDialog {
  etudeSolvabilite?: IEtudeSolvabilite;

  protected etudeSolvabiliteService = inject(EtudeSolvabiliteService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.etudeSolvabiliteService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
