import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { ProcedureMotif } from 'app/entities/enumerations/procedure-motif.model';
import { ProcedureStatut } from 'app/entities/enumerations/procedure-statut.model';
import { IProcedure } from 'app/entities/procedure/procedure.model';
import { ProcedureService } from 'app/entities/procedure/service/procedure.service';
import SharedModule from 'app/shared/shared.module';
import { StatutProcedureService } from '../service/statut-procedure.service';
import { IStatutProcedure } from '../statut-procedure.model';

import { StatutProcedureFormGroup, StatutProcedureFormService } from './statut-procedure-form.service';

@Component({
  selector: 'jhi-statut-procedure-update',
  templateUrl: './statut-procedure-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class StatutProcedureUpdate implements OnInit {
  isSaving = false;
  statutProcedure: IStatutProcedure | null = null;
  procedureStatutValues = Object.keys(ProcedureStatut);
  procedureMotifValues = Object.keys(ProcedureMotif);

  proceduresSharedCollection = signal<IProcedure[]>([]);

  protected statutProcedureService = inject(StatutProcedureService);
  protected statutProcedureFormService = inject(StatutProcedureFormService);
  protected procedureService = inject(ProcedureService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: StatutProcedureFormGroup = this.statutProcedureFormService.createStatutProcedureFormGroup();

  compareProcedure = (o1: IProcedure | null, o2: IProcedure | null): boolean => this.procedureService.compareProcedure(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ statutProcedure }) => {
      this.statutProcedure = statutProcedure;
      if (statutProcedure) {
        this.updateForm(statutProcedure);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const statutProcedure = this.statutProcedureFormService.getStatutProcedure(this.editForm);
    if (statutProcedure.id === null) {
      this.subscribeToSaveResponse(this.statutProcedureService.create(statutProcedure));
    } else {
      this.subscribeToSaveResponse(this.statutProcedureService.update(statutProcedure));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IStatutProcedure>>): void {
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

  protected updateForm(statutProcedure: IStatutProcedure): void {
    this.statutProcedure = statutProcedure;
    this.statutProcedureFormService.resetForm(this.editForm, statutProcedure);

    this.proceduresSharedCollection.set(
      this.procedureService.addProcedureToCollectionIfMissing<IProcedure>(this.proceduresSharedCollection(), statutProcedure.procedure),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.procedureService
      .query()
      .pipe(map((res: HttpResponse<IProcedure[]>) => res.body ?? []))
      .pipe(
        map((procedures: IProcedure[]) =>
          this.procedureService.addProcedureToCollectionIfMissing<IProcedure>(procedures, this.statutProcedure?.procedure),
        ),
      )
      .subscribe((procedures: IProcedure[]) => this.proceduresSharedCollection.set(procedures));
  }
}
