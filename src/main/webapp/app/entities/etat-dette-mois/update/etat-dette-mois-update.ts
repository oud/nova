import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { EcheancierService } from 'app/entities/echeancier/service/echeancier.service';
import SharedModule from 'app/shared/shared.module';
import { IEtatDetteMois } from '../etat-dette-mois.model';
import { EtatDetteMoisService } from '../service/etat-dette-mois.service';

import { EtatDetteMoisFormGroup, EtatDetteMoisFormService } from './etat-dette-mois-form.service';

@Component({
  selector: 'jhi-etat-dette-mois-update',
  templateUrl: './etat-dette-mois-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class EtatDetteMoisUpdate implements OnInit {
  isSaving = false;
  etatDetteMois: IEtatDetteMois | null = null;

  echeanciersSharedCollection = signal<IEcheancier[]>([]);
  dossiersSharedCollection = signal<IDossier[]>([]);

  protected etatDetteMoisService = inject(EtatDetteMoisService);
  protected etatDetteMoisFormService = inject(EtatDetteMoisFormService);
  protected echeancierService = inject(EcheancierService);
  protected dossierService = inject(DossierService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: EtatDetteMoisFormGroup = this.etatDetteMoisFormService.createEtatDetteMoisFormGroup();

  compareEcheancier = (o1: IEcheancier | null, o2: IEcheancier | null): boolean => this.echeancierService.compareEcheancier(o1, o2);

  compareDossier = (o1: IDossier | null, o2: IDossier | null): boolean => this.dossierService.compareDossier(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ etatDetteMois }) => {
      this.etatDetteMois = etatDetteMois;
      if (etatDetteMois) {
        this.updateForm(etatDetteMois);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const etatDetteMois = this.etatDetteMoisFormService.getEtatDetteMois(this.editForm);
    if (etatDetteMois.id === null) {
      this.subscribeToSaveResponse(this.etatDetteMoisService.create(etatDetteMois));
    } else {
      this.subscribeToSaveResponse(this.etatDetteMoisService.update(etatDetteMois));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IEtatDetteMois>>): void {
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

  protected updateForm(etatDetteMois: IEtatDetteMois): void {
    this.etatDetteMois = etatDetteMois;
    this.etatDetteMoisFormService.resetForm(this.editForm, etatDetteMois);

    this.echeanciersSharedCollection.set(
      this.echeancierService.addEcheancierToCollectionIfMissing<IEcheancier>(this.echeanciersSharedCollection(), etatDetteMois.echeancier),
    );
    this.dossiersSharedCollection.set(
      this.dossierService.addDossierToCollectionIfMissing<IDossier>(this.dossiersSharedCollection(), etatDetteMois.dossier),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.echeancierService
      .query()
      .pipe(map((res: HttpResponse<IEcheancier[]>) => res.body ?? []))
      .pipe(
        map((echeanciers: IEcheancier[]) =>
          this.echeancierService.addEcheancierToCollectionIfMissing<IEcheancier>(echeanciers, this.etatDetteMois?.echeancier),
        ),
      )
      .subscribe((echeanciers: IEcheancier[]) => this.echeanciersSharedCollection.set(echeanciers));

    this.dossierService
      .query()
      .pipe(map((res: HttpResponse<IDossier[]>) => res.body ?? []))
      .pipe(
        map((dossiers: IDossier[]) => this.dossierService.addDossierToCollectionIfMissing<IDossier>(dossiers, this.etatDetteMois?.dossier)),
      )
      .subscribe((dossiers: IDossier[]) => this.dossiersSharedCollection.set(dossiers));
  }
}
