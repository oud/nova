import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { DossierStatut } from 'app/entities/enumerations/dossier-statut.model';
import { StatutDossierMotif } from 'app/entities/enumerations/statut-dossier-motif.model';
import SharedModule from 'app/shared/shared.module';
import { StatutDossierService } from '../service/statut-dossier.service';
import { IStatutDossier } from '../statut-dossier.model';

import { StatutDossierFormGroup, StatutDossierFormService } from './statut-dossier-form.service';

@Component({
  selector: 'jhi-statut-dossier-update',
  templateUrl: './statut-dossier-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class StatutDossierUpdate implements OnInit {
  isSaving = false;
  statutDossier: IStatutDossier | null = null;
  dossierStatutValues = Object.keys(DossierStatut);
  statutDossierMotifValues = Object.keys(StatutDossierMotif);

  dossiersSharedCollection = signal<IDossier[]>([]);

  protected statutDossierService = inject(StatutDossierService);
  protected statutDossierFormService = inject(StatutDossierFormService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: StatutDossierFormGroup = this.statutDossierFormService.createStatutDossierFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ statutDossier }) => {
      this.statutDossier = statutDossier;
      if (statutDossier) {
        this.updateForm(statutDossier);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const statutDossier = this.statutDossierFormService.getStatutDossier(this.editForm);
    if (statutDossier.id === null) {
      this.subscribeToSaveResponse(this.statutDossierService.create(statutDossier));
    } else {
      this.subscribeToSaveResponse(this.statutDossierService.update(statutDossier));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IStatutDossier>>): void {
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

  protected updateForm(statutDossier: IStatutDossier): void {
    this.statutDossier = statutDossier;
    this.statutDossierFormService.resetForm(this.editForm, statutDossier);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), statutDossier.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(
        map((dossiers: IDossier[]) => this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.statutDossier?.dossier)),
      )
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
