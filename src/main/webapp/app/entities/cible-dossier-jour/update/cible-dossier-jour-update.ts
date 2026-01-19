import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { CodeCible } from 'app/entities/enumerations/code-cible.model';
import SharedModule from 'app/shared/shared.module';
import { ICibleDossierJour } from '../cible-dossier-jour.model';
import { CibleDossierJourService } from '../service/cible-dossier-jour.service';

import { CibleDossierJourFormGroup, CibleDossierJourFormService } from './cible-dossier-jour-form.service';

@Component({
  selector: 'jhi-cible-dossier-jour-update',
  templateUrl: './cible-dossier-jour-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class CibleDossierJourUpdate implements OnInit {
  isSaving = false;
  cibleDossierJour: ICibleDossierJour | null = null;
  codeCibleValues = Object.keys(CodeCible);

  dossiersSharedCollection = signal<IDossier[]>([]);

  protected cibleDossierJourService = inject(CibleDossierJourService);
  protected cibleDossierJourFormService = inject(CibleDossierJourFormService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CibleDossierJourFormGroup = this.cibleDossierJourFormService.createCibleDossierJourFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ cibleDossierJour }) => {
      this.cibleDossierJour = cibleDossierJour;
      if (cibleDossierJour) {
        this.updateForm(cibleDossierJour);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const cibleDossierJour = this.cibleDossierJourFormService.getCibleDossierJour(this.editForm);
    if (cibleDossierJour.id === null) {
      this.subscribeToSaveResponse(this.cibleDossierJourService.create(cibleDossierJour));
    } else {
      this.subscribeToSaveResponse(this.cibleDossierJourService.update(cibleDossierJour));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ICibleDossierJour>>): void {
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

  protected updateForm(cibleDossierJour: ICibleDossierJour): void {
    this.cibleDossierJour = cibleDossierJour;
    this.cibleDossierJourFormService.resetForm(this.editForm, cibleDossierJour);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), cibleDossierJour.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(
        map((dossiers: IDossier[]) =>
          this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.cibleDossierJour?.dossier),
        ),
      )
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
