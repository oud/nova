import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { EcheancierService } from 'app/entities/echeancier/service/echeancier.service';
import { StatutEcheancierMois } from 'app/entities/enumerations/statut-echeancier-mois.model';
import SharedModule from 'app/shared/shared.module';
import { IEcheancierMois } from '../echeancier-mois.model';
import { EcheancierMoisService } from '../service/echeancier-mois.service';

import { EcheancierMoisFormGroup, EcheancierMoisFormService } from './echeancier-mois-form.service';

@Component({
  selector: 'jhi-echeancier-mois-update',
  templateUrl: './echeancier-mois-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EcheancierMoisUpdate implements OnInit {
  isSaving = false;
  echeancierMois: IEcheancierMois | null = null;
  statutEcheancierMoisValues = Object.keys(StatutEcheancierMois);

  echeanciersSharedCollection = signal<IEcheancier[]>([]);

  protected echeancierMoisService = inject(EcheancierMoisService);
  protected echeancierMoisFormService = inject(EcheancierMoisFormService);
  protected echeancierService = inject(EcheancierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EcheancierMoisFormGroup = this.echeancierMoisFormService.createEcheancierMoisFormGroup();

  compareEcheancier = (o1: IEcheancier | null, o2: IEcheancier | null): boolean => this.echeancierService.compareEcheancier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ echeancierMois }) => {
      this.echeancierMois = echeancierMois;
      if (echeancierMois) {
        this.updateForm(echeancierMois);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const echeancierMois = this.echeancierMoisFormService.getEcheancierMois(this.editForm);
    if (echeancierMois.id === null) {
      this.subscribeToSaveResponse(this.echeancierMoisService.create(echeancierMois));
    } else {
      this.subscribeToSaveResponse(this.echeancierMoisService.update(echeancierMois));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEcheancierMois>>): void {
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

  protected updateForm(echeancierMois: IEcheancierMois): void {
    this.echeancierMois = echeancierMois;
    this.echeancierMoisFormService.resetForm(this.editForm, echeancierMois);

    this.echeanciersSharedCollection.set(
      this.echeancierService.addEcheancierToCollectionIfMissing<IEcheancier>(this.echeanciersSharedCollection(), echeancierMois.echeancier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.echeancierService
      .query()
      .pipe(map((res: HttpResponse<IEcheancier[]>) => res.body ?? []))
      .pipe(
        map((echeanciers: IEcheancier[]) =>
          this.echeancierService.addEcheancierToCollectionIfMissing<IEcheancier>(echeanciers, this.echeancierMois?.echeancier),
        ),
      )
      .subscribe((echeanciers: IEcheancier[]) => this.echeanciersSharedCollection.set(echeanciers));
  }
}
