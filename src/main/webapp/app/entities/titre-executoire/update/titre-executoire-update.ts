import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import SharedModule from 'app/shared/shared.module';
import { TitreExecutoireService } from '../service/titre-executoire.service';
import { ITitreExecutoire } from '../titre-executoire.model';

import { TitreExecutoireFormGroup, TitreExecutoireFormService } from './titre-executoire-form.service';

@Component({
  selector: 'jhi-titre-executoire-update',
  templateUrl: './titre-executoire-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class TitreExecutoireUpdate implements OnInit {
  isSaving = false;
  titreExecutoire: ITitreExecutoire | null = null;

  dossiersSharedCollection = signal<IDossier[]>([]);

  protected titreExecutoireService = inject(TitreExecutoireService);
  protected titreExecutoireFormService = inject(TitreExecutoireFormService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TitreExecutoireFormGroup = this.titreExecutoireFormService.createTitreExecutoireFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ titreExecutoire }) => {
      this.titreExecutoire = titreExecutoire;
      if (titreExecutoire) {
        this.updateForm(titreExecutoire);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const titreExecutoire = this.titreExecutoireFormService.getTitreExecutoire(this.editForm);
    if (titreExecutoire.id === null) {
      this.subscribeToSaveResponse(this.titreExecutoireService.create(titreExecutoire));
    } else {
      this.subscribeToSaveResponse(this.titreExecutoireService.update(titreExecutoire));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ITitreExecutoire>>): void {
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

  protected updateForm(titreExecutoire: ITitreExecutoire): void {
    this.titreExecutoire = titreExecutoire;
    this.titreExecutoireFormService.resetForm(this.editForm, titreExecutoire);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), titreExecutoire.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(
        map((dossiers: IDossier[]) =>
          this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.titreExecutoire?.dossier),
        ),
      )
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
