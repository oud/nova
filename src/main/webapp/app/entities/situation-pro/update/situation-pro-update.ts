import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { IPersonne } from 'app/entities/personne/personne.model';
import { PersonneService } from 'app/entities/personne/service/personne.service';
import SharedModule from 'app/shared/shared.module';
import { SituationProService } from '../service/situation-pro.service';
import { ISituationPro } from '../situation-pro.model';

import { SituationProFormGroup, SituationProFormService } from './situation-pro-form.service';

@Component({
  selector: 'jhi-situation-pro-update',
  templateUrl: './situation-pro-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class SituationProUpdate implements OnInit {
  isSaving = false;
  situationPro: ISituationPro | null = null;

  personnesSharedCollection = signal<IPersonne[]>([]);

  protected situationProService = inject(SituationProService);
  protected situationProFormService = inject(SituationProFormService);
  protected personneService = inject(PersonneService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: SituationProFormGroup = this.situationProFormService.createSituationProFormGroup();

  comparePersonne = (o1: IPersonne | null, o2: IPersonne | null): boolean => this.personneService.comparePersonne(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ situationPro }) => {
      this.situationPro = situationPro;
      if (situationPro) {
        this.updateForm(situationPro);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const situationPro = this.situationProFormService.getSituationPro(this.editForm);
    if (situationPro.id === null) {
      this.subscribeToSaveResponse(this.situationProService.create(situationPro));
    } else {
      this.subscribeToSaveResponse(this.situationProService.update(situationPro));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ISituationPro>>): void {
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

  protected updateForm(situationPro: ISituationPro): void {
    this.situationPro = situationPro;
    this.situationProFormService.resetForm(this.editForm, situationPro);

    this.personnesSharedCollection.set(
      this.personneService.addPersonneToCollectionIfMissing<IPersonne>(this.personnesSharedCollection(), situationPro.debiteur),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.personneService
      .query()
      .pipe(map((res: HttpResponse<IPersonne[]>) => res.body ?? []))
      .pipe(
        map((personnes: IPersonne[]) =>
          this.personneService.addPersonneToCollectionIfMissing<IPersonne>(personnes, this.situationPro?.debiteur),
        ),
      )
      .subscribe((personnes: IPersonne[]) => this.personnesSharedCollection.set(personnes));
  }
}
