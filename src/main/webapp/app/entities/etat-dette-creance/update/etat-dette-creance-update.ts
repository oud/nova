import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { EcheancierService } from 'app/entities/echeancier/service/echeancier.service';
import { TypeCreance } from 'app/entities/enumerations/type-creance.model';
import SharedModule from 'app/shared/shared.module';
import { IEtatDetteCreance } from '../etat-dette-creance.model';
import { EtatDetteCreanceService } from '../service/etat-dette-creance.service';

import { EtatDetteCreanceFormGroup, EtatDetteCreanceFormService } from './etat-dette-creance-form.service';

@Component({
  selector: 'jhi-etat-dette-creance-update',
  templateUrl: './etat-dette-creance-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EtatDetteCreanceUpdate implements OnInit {
  isSaving = false;
  etatDetteCreance: IEtatDetteCreance | null = null;
  typeCreanceValues = Object.keys(TypeCreance);

  echeanciersSharedCollection = signal<IEcheancier[]>([]);

  protected etatDetteCreanceService = inject(EtatDetteCreanceService);
  protected etatDetteCreanceFormService = inject(EtatDetteCreanceFormService);
  protected echeancierService = inject(EcheancierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EtatDetteCreanceFormGroup = this.etatDetteCreanceFormService.createEtatDetteCreanceFormGroup();

  compareEcheancier = (o1: IEcheancier | null, o2: IEcheancier | null): boolean => this.echeancierService.compareEcheancier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ etatDetteCreance }) => {
      this.etatDetteCreance = etatDetteCreance;
      if (etatDetteCreance) {
        this.updateForm(etatDetteCreance);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const etatDetteCreance = this.etatDetteCreanceFormService.getEtatDetteCreance(this.editForm);
    if (etatDetteCreance.id === null) {
      this.subscribeToSaveResponse(this.etatDetteCreanceService.create(etatDetteCreance));
    } else {
      this.subscribeToSaveResponse(this.etatDetteCreanceService.update(etatDetteCreance));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEtatDetteCreance>>): void {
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

  protected updateForm(etatDetteCreance: IEtatDetteCreance): void {
    this.etatDetteCreance = etatDetteCreance;
    this.etatDetteCreanceFormService.resetForm(this.editForm, etatDetteCreance);

    this.echeanciersSharedCollection.set(
      this.echeancierService.addEcheancierToCollectionIfMissing<IEcheancier>(
        this.echeanciersSharedCollection(),
        etatDetteCreance.echeancier,
      ),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.echeancierService
      .query()
      .pipe(map((res: HttpResponse<IEcheancier[]>) => res.body ?? []))
      .pipe(
        map((echeanciers: IEcheancier[]) =>
          this.echeancierService.addEcheancierToCollectionIfMissing<IEcheancier>(echeanciers, this.etatDetteCreance?.echeancier),
        ),
      )
      .subscribe((echeanciers: IEcheancier[]) => this.echeanciersSharedCollection.set(echeanciers));
  }
}
