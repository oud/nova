import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDemarche } from 'app/entities/demarche/demarche.model';
import { DemarcheService } from 'app/entities/demarche/service/demarche.service';
import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { OrigineAction } from 'app/entities/enumerations/origine-action.model';
import SharedModule from 'app/shared/shared.module';
import { IHistoriqueAction } from '../historique-action.model';
import { HistoriqueActionService } from '../service/historique-action.service';

import { HistoriqueActionFormGroup, HistoriqueActionFormService } from './historique-action-form.service';

@Component({
  selector: 'jhi-historique-action-update',
  templateUrl: './historique-action-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class HistoriqueActionUpdate implements OnInit {
  isSaving = false;
  historiqueAction: IHistoriqueAction | null = null;
  origineActionValues = Object.keys(OrigineAction);

  dossiersSharedCollection = signal<IDossier[]>([]);
  demarchesSharedCollection = signal<IDemarche[]>([]);

  protected historiqueActionService = inject(HistoriqueActionService);
  protected historiqueActionFormService = inject(HistoriqueActionFormService);
  protected dossierService = inject(DossierService);
  protected demarcheService = inject(DemarcheService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: HistoriqueActionFormGroup = this.historiqueActionFormService.createHistoriqueActionFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  compareDemarche = (o1: IDemarche | null, o2: IDemarche | null): boolean => this.demarcheService.compareDemarche(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ historiqueAction }) => {
      this.historiqueAction = historiqueAction;
      if (historiqueAction) {
        this.updateForm(historiqueAction);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const historiqueAction = this.historiqueActionFormService.getHistoriqueAction(this.editForm);
    if (historiqueAction.id === null) {
      this.subscribeToSaveResponse(this.historiqueActionService.create(historiqueAction));
    } else {
      this.subscribeToSaveResponse(this.historiqueActionService.update(historiqueAction));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IHistoriqueAction>>): void {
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

  protected updateForm(historiqueAction: IHistoriqueAction): void {
    this.historiqueAction = historiqueAction;
    this.historiqueActionFormService.resetForm(this.editForm, historiqueAction);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), historiqueAction.dossier),
    );
    this.demarchesSharedCollection.set(
      this.demarcheService.addDemarcheToCollectionIfMissing<IDemarche>(this.demarchesSharedCollection(), historiqueAction.demarche),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(
        map((dossiers: IDossier[]) =>
          this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.historiqueAction?.dossier),
        ),
      )
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));

    this.demarcheService
      .query()
      .pipe(map((res: HttpResponse<IDemarche[]>) => res.body ?? []))
      .pipe(
        map((demarches: IDemarche[]) =>
          this.demarcheService.addDemarcheToCollectionIfMissing<IDemarche>(demarches, this.historiqueAction?.demarche),
        ),
      )
      .subscribe((demarches: IDemarche[]) => this.demarchesSharedCollection.set(demarches));
  }
}
