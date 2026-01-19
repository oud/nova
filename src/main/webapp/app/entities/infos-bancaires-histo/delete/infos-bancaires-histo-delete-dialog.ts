import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import SharedModule from 'app/shared/shared.module';
import { IInfosBancairesHisto } from '../infos-bancaires-histo.model';
import { InfosBancairesHistoService } from '../service/infos-bancaires-histo.service';

@Component({
  templateUrl: './infos-bancaires-histo-delete-dialog.html',
  imports: [SharedModule, FormsModule],
})
export class InfosBancairesHistoDeleteDialog {
  infosBancairesHisto?: IInfosBancairesHisto;

  protected infosBancairesHistoService = inject(InfosBancairesHistoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.infosBancairesHistoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
