import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { ProcedureNature } from 'app/entities/enumerations/procedure-nature.model';
import SharedModule from 'app/shared/shared.module';
import { IProcedure } from '../procedure.model';
import { ProcedureService } from '../service/procedure.service';

import { ProcedureFormGroup, ProcedureFormService } from './procedure-form.service';

@Component({
  selector: 'jhi-procedure-update',
  templateUrl: './procedure-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class ProcedureUpdate implements OnInit {
  isSaving = false;
  procedure: IProcedure | null = null;
  procedureNatureValues = Object.keys(ProcedureNature);

  dossiersSharedCollection = signal<IDossier[]>([]);

  protected procedureService = inject(ProcedureService);
  protected procedureFormService = inject(ProcedureFormService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ProcedureFormGroup = this.procedureFormService.createProcedureFormGroup();

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ procedure }) => {
      this.procedure = procedure;
      if (procedure) {
        this.updateForm(procedure);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const procedure = this.procedureFormService.getProcedure(this.editForm);
    if (procedure.id === null) {
      this.subscribeToSaveResponse(this.procedureService.create(procedure));
    } else {
      this.subscribeToSaveResponse(this.procedureService.update(procedure));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IProcedure>>): void {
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

  protected updateForm(procedure: IProcedure): void {
    this.procedure = procedure;
    this.procedureFormService.resetForm(this.editForm, procedure);

    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), procedure.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(map((dossiers: IDossier[]) => this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.procedure?.dossier)))
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
