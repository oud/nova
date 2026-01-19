import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { CodeEtatSolvabilite } from 'app/entities/enumerations/code-etat-solvabilite.model';
import { IEtudeSolvabilite } from 'app/entities/etude-solvabilite/etude-solvabilite.model';
import { EtudeSolvabiliteService } from 'app/entities/etude-solvabilite/service/etude-solvabilite.service';
import SharedModule from 'app/shared/shared.module';
import { IMoisSolvabilite } from '../mois-solvabilite.model';
import { MoisSolvabiliteService } from '../service/mois-solvabilite.service';

import { MoisSolvabiliteFormGroup, MoisSolvabiliteFormService } from './mois-solvabilite-form.service';

@Component({
  selector: 'jhi-mois-solvabilite-update',
  templateUrl: './mois-solvabilite-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class MoisSolvabiliteUpdate implements OnInit {
  isSaving = false;
  moisSolvabilite: IMoisSolvabilite | null = null;
  codeEtatSolvabiliteValues = Object.keys(CodeEtatSolvabilite);

  etudeSolvabilitesSharedCollection = signal<IEtudeSolvabilite[]>([]);

  protected moisSolvabiliteService = inject(MoisSolvabiliteService);
  protected moisSolvabiliteFormService = inject(MoisSolvabiliteFormService);
  protected etudeSolvabiliteService = inject(EtudeSolvabiliteService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MoisSolvabiliteFormGroup = this.moisSolvabiliteFormService.createMoisSolvabiliteFormGroup();

  compareEtudeSolvabilite = (o1: IEtudeSolvabilite | null, o2: IEtudeSolvabilite | null): boolean =>
    this.etudeSolvabiliteService.compareEtudeSolvabilite(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ moisSolvabilite }) => {
      this.moisSolvabilite = moisSolvabilite;
      if (moisSolvabilite) {
        this.updateForm(moisSolvabilite);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const moisSolvabilite = this.moisSolvabiliteFormService.getMoisSolvabilite(this.editForm);
    if (moisSolvabilite.id === null) {
      this.subscribeToSaveResponse(this.moisSolvabiliteService.create(moisSolvabilite));
    } else {
      this.subscribeToSaveResponse(this.moisSolvabiliteService.update(moisSolvabilite));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IMoisSolvabilite>>): void {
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

  protected updateForm(moisSolvabilite: IMoisSolvabilite): void {
    this.moisSolvabilite = moisSolvabilite;
    this.moisSolvabiliteFormService.resetForm(this.editForm, moisSolvabilite);

    this.etudeSolvabilitesSharedCollection.set(
      this.etudeSolvabiliteService.addEtudeSolvabiliteToCollectionIfMissing<IEtudeSolvabilite>(
        this.etudeSolvabilitesSharedCollection(),
        moisSolvabilite.etudeSolvabilite,
      ),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.etudeSolvabiliteService
      .query()
      .pipe(map((res: HttpResponse<IEtudeSolvabilite[]>) => res.body ?? []))
      .pipe(
        map((etudeSolvabilites: IEtudeSolvabilite[]) =>
          this.etudeSolvabiliteService.addEtudeSolvabiliteToCollectionIfMissing<IEtudeSolvabilite>(
            etudeSolvabilites,
            this.moisSolvabilite?.etudeSolvabilite,
          ),
        ),
      )
      .subscribe((etudeSolvabilites: IEtudeSolvabilite[]) => this.etudeSolvabilitesSharedCollection.set(etudeSolvabilites));
  }
}
