import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IPersonne } from 'app/entities/personne/personne.model';
import { PersonneService } from 'app/entities/personne/service/personne.service';
import { VerificationService } from 'app/entities/verification/service/verification.service';
import { IVerification } from 'app/entities/verification/verification.model';
import SharedModule from 'app/shared/shared.module';
import { IDossier } from '../dossier.model';
import { DossierService } from '../service/dossier.service';

import { DossierFormGroup, DossierFormService } from './dossier-form.service';

@Component({
  selector: 'jhi-dossier-update',
  templateUrl: './dossier-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class DossierUpdate implements OnInit {
  isSaving = false;
  dossier: IDossier | null = null;

  verificationsCollection = signal<IVerification[]>([]);
  personnesSharedCollection = signal<IPersonne[]>([]);

  protected dossierService = inject(DossierService);
  protected dossierFormService = inject(DossierFormService);
  protected verificationService = inject(VerificationService);
  protected personneService = inject(PersonneService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DossierFormGroup = this.dossierFormService.createDossierFormGroup();

  compareVerification = (o1: IVerification | null, o2: IVerification | null): boolean =>
    this.verificationService.compareVerification(o1, o2);

  comparePersonne = (o1: IPersonne | null, o2: IPersonne | null): boolean => this.personneService.comparePersonne(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ dossier }) => {
      this.dossier = dossier;
      if (dossier) {
        this.updateForm(dossier);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const dossier = this.dossierFormService.getDossier(this.editForm);
    if (dossier.id === null) {
      this.subscribeToSaveResponse(this.dossierService.create(dossier));
    } else {
      this.subscribeToSaveResponse(this.dossierService.update(dossier));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDossier>>): void {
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

  protected updateForm(dossier: IDossier): void {
    this.dossier = dossier;
    this.dossierFormService.resetForm(this.editForm, dossier);

    this.verificationsCollection.set(
      this.verificationService.addVerificationToCollectionIfMissing<IVerification>(this.verificationsCollection(), dossier.verification),
    );
    this.personnesSharedCollection.set(
      this.personneService.addPersonneToCollectionIfMissing<IPersonne>(
        this.personnesSharedCollection(),
        dossier.debiteur,
        dossier.creancier,
      ),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.verificationService
      .query({ filter: 'dossier-is-null' })
      .pipe(map((res: HttpResponse<IVerification[]>) => res.body ?? []))
      .pipe(
        map((verifications: IVerification[]) =>
          this.verificationService.addVerificationToCollectionIfMissing<IVerification>(verifications, this.dossier?.verification),
        ),
      )
      .subscribe((verifications: IVerification[]) => this.verificationsCollection.set(verifications));

    this.personneService
      .query()
      .pipe(map((res: HttpResponse<IPersonne[]>) => res.body ?? []))
      .pipe(
        map((personnes: IPersonne[]) =>
          this.personneService.addPersonneToCollectionIfMissing<IPersonne>(personnes, this.dossier?.debiteur, this.dossier?.creancier),
        ),
      )
      .subscribe((personnes: IPersonne[]) => this.personnesSharedCollection.set(personnes));
  }
}
