import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import SharedModule from 'app/shared/shared.module';
import { IEtudeSolvabilite } from '../etude-solvabilite.model';
import { EtudeSolvabiliteService } from '../service/etude-solvabilite.service';

import { EtudeSolvabiliteFormGroup, EtudeSolvabiliteFormService } from './etude-solvabilite-form.service';

@Component({
  selector: 'jhi-etude-solvabilite-update',
  templateUrl: './etude-solvabilite-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EtudeSolvabiliteUpdate implements OnInit {
  isSaving = false;
  etudeSolvabilite: IEtudeSolvabilite | null = null;

  dossiersSharedCollection = signal<IDossier[]>([]);

  protected etudeSolvabiliteService = inject(EtudeSolvabiliteService);
  protected etudeSolvabiliteFormService = inject(EtudeSolvabiliteFormService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EtudeSolvabiliteFormGroup = this.etudeSolvabiliteFormService.createEtudeSolvabiliteFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ etudeSolvabilite }) => {
      this.etudeSolvabilite = etudeSolvabilite;
      if (etudeSolvabilite) {
        this.updateForm(etudeSolvabilite);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const etudeSolvabilite = this.etudeSolvabiliteFormService.getEtudeSolvabilite(this.editForm);
    if (etudeSolvabilite.id === null) {
      this.subscribeToSaveResponse(this.etudeSolvabiliteService.create(etudeSolvabilite));
    } else {
      this.subscribeToSaveResponse(this.etudeSolvabiliteService.update(etudeSolvabilite));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEtudeSolvabilite>>): void {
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

  protected updateForm(etudeSolvabilite: IEtudeSolvabilite): void {
    this.etudeSolvabilite = etudeSolvabilite;
    this.etudeSolvabiliteFormService.resetForm(this.editForm, etudeSolvabilite);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), etudeSolvabilite.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(
        map((dossiers: IDossier[]) =>
          this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.etudeSolvabilite?.dossier),
        ),
      )
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
