import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { StatutEcheancierMois } from 'app/entities/enumerations/statut-echeancier-mois.model';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';
import { EcheancierMoisStatutHistoService } from '../service/echeancier-mois-statut-histo.service';

import { EcheancierMoisStatutHistoFormGroup, EcheancierMoisStatutHistoFormService } from './echeancier-mois-statut-histo-form.service';

@Component({
  selector: 'jhi-echeancier-mois-statut-histo-update',
  templateUrl: './echeancier-mois-statut-histo-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EcheancierMoisStatutHistoUpdate implements OnInit {
  isSaving = false;
  echeancierMoisStatutHisto: IEcheancierMoisStatutHisto | null = null;
  statutEcheancierMoisValues = Object.keys(StatutEcheancierMois);

  protected echeancierMoisStatutHistoService = inject(EcheancierMoisStatutHistoService);
  protected echeancierMoisStatutHistoFormService = inject(EcheancierMoisStatutHistoFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EcheancierMoisStatutHistoFormGroup = this.echeancierMoisStatutHistoFormService.createEcheancierMoisStatutHistoFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ echeancierMoisStatutHisto }) => {
      this.echeancierMoisStatutHisto = echeancierMoisStatutHisto;
      if (echeancierMoisStatutHisto) {
        this.updateForm(echeancierMoisStatutHisto);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const echeancierMoisStatutHisto = this.echeancierMoisStatutHistoFormService.getEcheancierMoisStatutHisto(this.editForm);
    if (echeancierMoisStatutHisto.id === null) {
      this.subscribeToSaveResponse(this.echeancierMoisStatutHistoService.create(echeancierMoisStatutHisto));
    } else {
      this.subscribeToSaveResponse(this.echeancierMoisStatutHistoService.update(echeancierMoisStatutHisto));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEcheancierMoisStatutHisto>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(echeancierMoisStatutHisto: IEcheancierMoisStatutHisto): void {
    this.echeancierMoisStatutHisto = echeancierMoisStatutHisto;
    this.echeancierMoisStatutHistoFormService.resetForm(this.editForm, echeancierMoisStatutHisto);
  }
}
