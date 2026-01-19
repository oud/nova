import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { CodeMotifAnnulationPenalite } from 'app/entities/enumerations/code-motif-annulation-penalite.model';
import { CodeMotifRemisePenalite } from 'app/entities/enumerations/code-motif-remise-penalite.model';
import SharedModule from 'app/shared/shared.module';
import { IPenalite } from '../penalite.model';
import { PenaliteService } from '../service/penalite.service';

import { PenaliteFormGroup, PenaliteFormService } from './penalite-form.service';

@Component({
  selector: 'jhi-penalite-update',
  templateUrl: './penalite-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class PenaliteUpdate implements OnInit {
  isSaving = false;
  penalite: IPenalite | null = null;
  codeMotifRemisePenaliteValues = Object.keys(CodeMotifRemisePenalite);
  codeMotifAnnulationPenaliteValues = Object.keys(CodeMotifAnnulationPenalite);

  dossiersSharedCollection = signal<IDossier[]>([]);

  protected penaliteService = inject(PenaliteService);
  protected penaliteFormService = inject(PenaliteFormService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PenaliteFormGroup = this.penaliteFormService.createPenaliteFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ penalite }) => {
      this.penalite = penalite;
      if (penalite) {
        this.updateForm(penalite);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const penalite = this.penaliteFormService.getPenalite(this.editForm);
    if (penalite.id === null) {
      this.subscribeToSaveResponse(this.penaliteService.create(penalite));
    } else {
      this.subscribeToSaveResponse(this.penaliteService.update(penalite));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IPenalite>>): void {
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

  protected updateForm(penalite: IPenalite): void {
    this.penalite = penalite;
    this.penaliteFormService.resetForm(this.editForm, penalite);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), penalite.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(map((dossiers: IDossier[]) => this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.penalite?.dossier)))
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
