import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IPersonne } from '../personne.model';
import { PersonneService } from '../service/personne.service';

@Component({
  templateUrl: './personne-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class PersonneDeleteDialog {
  personne?: IPersonne;

  protected personneService = inject(PersonneService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.personneService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
