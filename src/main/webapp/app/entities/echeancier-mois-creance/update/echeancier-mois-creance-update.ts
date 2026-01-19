import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IEcheancierMois } from 'app/entities/echeancier-mois/echeancier-mois.model';
import { EcheancierMoisService } from 'app/entities/echeancier-mois/service/echeancier-mois.service';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMoisCreance } from '../echeancier-mois-creance.model';
import { EcheancierMoisCreanceService } from '../service/echeancier-mois-creance.service';

import { EcheancierMoisCreanceFormGroup, EcheancierMoisCreanceFormService } from './echeancier-mois-creance-form.service';

@Component({
  selector: 'jhi-echeancier-mois-creance-update',
  templateUrl: './echeancier-mois-creance-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EcheancierMoisCreanceUpdate implements OnInit {
  isSaving = false;
  echeancierMoisCreance: IEcheancierMoisCreance | null = null;

  echeancierMoisSharedCollection = signal<IEcheancierMois[]>([]);

  protected echeancierMoisCreanceService = inject(EcheancierMoisCreanceService);
  protected echeancierMoisCreanceFormService = inject(EcheancierMoisCreanceFormService);
  protected echeancierMoisService = inject(EcheancierMoisService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EcheancierMoisCreanceFormGroup = this.echeancierMoisCreanceFormService.createEcheancierMoisCreanceFormGroup();

  compareEcheancierMois = (o1: IEcheancierMois | null, o2: IEcheancierMois | null): boolean =>
    this.echeancierMoisService.compareEcheancierMois(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ echeancierMoisCreance }) => {
      this.echeancierMoisCreance = echeancierMoisCreance;
      if (echeancierMoisCreance) {
        this.updateForm(echeancierMoisCreance);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const echeancierMoisCreance = this.echeancierMoisCreanceFormService.getEcheancierMoisCreance(this.editForm);
    if (echeancierMoisCreance.id === null) {
      this.subscribeToSaveResponse(this.echeancierMoisCreanceService.create(echeancierMoisCreance));
    } else {
      this.subscribeToSaveResponse(this.echeancierMoisCreanceService.update(echeancierMoisCreance));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEcheancierMoisCreance>>): void {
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

  protected updateForm(echeancierMoisCreance: IEcheancierMoisCreance): void {
    this.echeancierMoisCreance = echeancierMoisCreance;
    this.echeancierMoisCreanceFormService.resetForm(this.editForm, echeancierMoisCreance);

    this.echeancierMoisSharedCollection.set(
      this.echeancierMoisService.addEcheancierMoisToCollectionIfMissing<IEcheancierMois>(
        this.echeancierMoisSharedCollection(),
        echeancierMoisCreance.echeancierMois,
      ),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.echeancierMoisService
      .query()
      .pipe(map((res: HttpResponse<IEcheancierMois[]>) => res.body ?? []))
      .pipe(
        map((echeancierMois: IEcheancierMois[]) =>
          this.echeancierMoisService.addEcheancierMoisToCollectionIfMissing<IEcheancierMois>(
            echeancierMois,
            this.echeancierMoisCreance?.echeancierMois,
          ),
        ),
      )
      .subscribe((echeancierMois: IEcheancierMois[]) => this.echeancierMoisSharedCollection.set(echeancierMois));
  }
}
