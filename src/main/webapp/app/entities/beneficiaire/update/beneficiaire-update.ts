import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IPersonne } from 'app/entities/personne/personne.model';
import { PersonneService } from 'app/entities/personne/service/personne.service';
import { TitreExecutoireService } from 'app/entities/titre-executoire/service/titre-executoire.service';
import { ITitreExecutoire } from 'app/entities/titre-executoire/titre-executoire.model';
import SharedModule from 'app/shared/shared.module';
import { IBeneficiaire } from '../beneficiaire.model';
import { BeneficiaireService } from '../service/beneficiaire.service';

import { BeneficiaireFormGroup, BeneficiaireFormService } from './beneficiaire-form.service';

@Component({
  selector: 'jhi-beneficiaire-update',
  templateUrl: './beneficiaire-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class BeneficiaireUpdate implements OnInit {
  isSaving = false;
  beneficiaire: IBeneficiaire | null = null;

  titreExecutoiresSharedCollection = signal<ITitreExecutoire[]>([]);
  personnesSharedCollection = signal<IPersonne[]>([]);

  protected beneficiaireService = inject(BeneficiaireService);
  protected beneficiaireFormService = inject(BeneficiaireFormService);
  protected titreExecutoireService = inject(TitreExecutoireService);
  protected personneService = inject(PersonneService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: BeneficiaireFormGroup = this.beneficiaireFormService.createBeneficiaireFormGroup();

  compareTitreExecutoire = (o1: ITitreExecutoire | null, o2: ITitreExecutoire | null): boolean =>
    this.titreExecutoireService.compareTitreExecutoire(o1, o2);

  comparePersonne = (o1: IPersonne | null, o2: IPersonne | null): boolean => this.personneService.comparePersonne(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ beneficiaire }) => {
      this.beneficiaire = beneficiaire;
      if (beneficiaire) {
        this.updateForm(beneficiaire);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const beneficiaire = this.beneficiaireFormService.getBeneficiaire(this.editForm);
    if (beneficiaire.id === null) {
      this.subscribeToSaveResponse(this.beneficiaireService.create(beneficiaire));
    } else {
      this.subscribeToSaveResponse(this.beneficiaireService.update(beneficiaire));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IBeneficiaire>>): void {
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

  protected updateForm(beneficiaire: IBeneficiaire): void {
    this.beneficiaire = beneficiaire;
    this.beneficiaireFormService.resetForm(this.editForm, beneficiaire);

    this.titreExecutoiresSharedCollection.set(
      this.titreExecutoireService.addTitreExecutoireToCollectionIfMissing<ITitreExecutoire>(
        this.titreExecutoiresSharedCollection(),
        beneficiaire.titreExecutoire,
      ),
    );
    this.personnesSharedCollection.set(
      this.personneService.addPersonneToCollectionIfMissing<IPersonne>(this.personnesSharedCollection(), beneficiaire.personne),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.titreExecutoireService
      .query()
      .pipe(map((res: HttpResponse<ITitreExecutoire[]>) => res.body ?? []))
      .pipe(
        map((titreExecutoires: ITitreExecutoire[]) =>
          this.titreExecutoireService.addTitreExecutoireToCollectionIfMissing<ITitreExecutoire>(
            titreExecutoires,
            this.beneficiaire?.titreExecutoire,
          ),
        ),
      )
      .subscribe((titreExecutoires: ITitreExecutoire[]) => this.titreExecutoiresSharedCollection.set(titreExecutoires));

    this.personneService
      .query()
      .pipe(map((res: HttpResponse<IPersonne[]>) => res.body ?? []))
      .pipe(
        map((personnes: IPersonne[]) =>
          this.personneService.addPersonneToCollectionIfMissing<IPersonne>(personnes, this.beneficiaire?.personne),
        ),
      )
      .subscribe((personnes: IPersonne[]) => this.personnesSharedCollection.set(personnes));
  }
}
