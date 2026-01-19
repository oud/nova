import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { CodeMotifHorsDecret } from 'app/entities/enumerations/code-motif-hors-decret.model';
import { MotifDette } from 'app/entities/enumerations/motif-dette.model';
import { TypeRemboursement } from 'app/entities/enumerations/type-remboursement.model';
import { IEtudeSolvabilite } from 'app/entities/etude-solvabilite/etude-solvabilite.model';
import { EtudeSolvabiliteService } from 'app/entities/etude-solvabilite/service/etude-solvabilite.service';
import { IPenalite } from 'app/entities/penalite/penalite.model';
import { PenaliteService } from 'app/entities/penalite/service/penalite.service';
import { IProcedure } from 'app/entities/procedure/procedure.model';
import { ProcedureService } from 'app/entities/procedure/service/procedure.service';
import SharedModule from 'app/shared/shared.module';

import { IEcheancier } from '../echeancier.model';
import { EcheancierFormService, EcheancierFormGroup } from './echeancier-form.service';
import { EcheancierService } from '../service/echeancier.service';

@Component({
  selector: 'jhi-echeancier-update',
  templateUrl: './echeancier-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EcheancierUpdate implements OnInit {
  isSaving = false;
  echeancier: IEcheancier | null = null;
  motifDetteValues = Object.keys(MotifDette);
  typeRemboursementValues = Object.keys(TypeRemboursement);
  codeMotifHorsDecretValues = Object.keys(CodeMotifHorsDecret);

  penalitesSharedCollection = signal<IPenalite[]>([]);
  etudeSolvabilitesSharedCollection = signal<IEtudeSolvabilite[]>([]);
  proceduresSharedCollection = signal<IProcedure[]>([]);

  protected echeancierService = inject(EcheancierService);
  protected echeancierFormService = inject(EcheancierFormService);
  protected penaliteService = inject(PenaliteService);
  protected etudeSolvabiliteService = inject(EtudeSolvabiliteService);
  protected procedureService = inject(ProcedureService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EcheancierFormGroup = this.echeancierFormService.createEcheancierFormGroup();

  comparePenalite = (o1: IPenalite | null, o2: IPenalite | null): boolean => this.penaliteService.comparePenalite(o1, o2);

  compareEtudeSolvabilite = (o1: IEtudeSolvabilite | null, o2: IEtudeSolvabilite | null): boolean =>
    this.etudeSolvabiliteService.compareEtudeSolvabilite(o1, o2);

  compareProcedure = (o1: IProcedure | null, o2: IProcedure | null): boolean => this.procedureService.compareProcedure(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ echeancier }) => {
      this.echeancier = echeancier;
      if (echeancier) {
        this.updateForm(echeancier);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const echeancier = this.echeancierFormService.getEcheancier(this.editForm);
    if (echeancier.id === null) {
      this.subscribeToSaveResponse(this.echeancierService.create(echeancier));
    } else {
      this.subscribeToSaveResponse(this.echeancierService.update(echeancier));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEcheancier>>): void {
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

  protected updateForm(echeancier: IEcheancier): void {
    this.echeancier = echeancier;
    this.echeancierFormService.resetForm(this.editForm, echeancier);

    this.penalitesSharedCollection.set(
      this.penaliteService.addPenaliteToCollectionIfMissing<IPenalite>(this.penalitesSharedCollection(), echeancier.penalite),
    );
    this.etudeSolvabilitesSharedCollection.set(
      this.etudeSolvabiliteService.addEtudeSolvabiliteToCollectionIfMissing<IEtudeSolvabilite>(
        this.etudeSolvabilitesSharedCollection(),
        echeancier.etude,
      ),
    );
    this.proceduresSharedCollection.set(
      this.procedureService.addProcedureToCollectionIfMissing<IProcedure>(this.proceduresSharedCollection(), echeancier.procedure),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.penaliteService
      .query()
      .pipe(map((res: HttpResponse<IPenalite[]>) => res.body ?? []))
      .pipe(
        map((penalites: IPenalite[]) =>
          this.penaliteService.addPenaliteToCollectionIfMissing<IPenalite>(penalites, this.echeancier?.penalite),
        ),
      )
      .subscribe((penalites: IPenalite[]) => this.penalitesSharedCollection.set(penalites));

    this.etudeSolvabiliteService
      .query()
      .pipe(map((res: HttpResponse<IEtudeSolvabilite[]>) => res.body ?? []))
      .pipe(
        map((etudeSolvabilites: IEtudeSolvabilite[]) =>
          this.etudeSolvabiliteService.addEtudeSolvabiliteToCollectionIfMissing<IEtudeSolvabilite>(
            etudeSolvabilites,
            this.echeancier?.etude,
          ),
        ),
      )
      .subscribe((etudeSolvabilites: IEtudeSolvabilite[]) => this.etudeSolvabilitesSharedCollection.set(etudeSolvabilites));

    this.procedureService
      .query()
      .pipe(map((res: HttpResponse<IProcedure[]>) => res.body ?? []))
      .pipe(
        map((procedures: IProcedure[]) =>
          this.procedureService.addProcedureToCollectionIfMissing<IProcedure>(procedures, this.echeancier?.procedure),
        ),
      )
      .subscribe((procedures: IProcedure[]) => this.proceduresSharedCollection.set(procedures));
  }
}
