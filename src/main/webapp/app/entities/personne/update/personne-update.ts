import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { OrganismeRattachement } from 'app/entities/enumerations/organisme-rattachement.model';
import SharedModule from 'app/shared/shared.module';
import { IPersonne } from '../personne.model';
import { PersonneService } from '../service/personne.service';

import { PersonneFormGroup, PersonneFormService } from './personne-form.service';

@Component({
  selector: 'jhi-personne-update',
  templateUrl: './personne-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class PersonneUpdate implements OnInit {
  isSaving = false;
  personne: IPersonne | null = null;
  organismeRattachementValues = Object.keys(OrganismeRattachement);

  protected personneService = inject(PersonneService);
  protected personneFormService = inject(PersonneFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PersonneFormGroup = this.personneFormService.createPersonneFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ personne }) => {
      this.personne = personne;
      if (personne) {
        this.updateForm(personne);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const personne = this.personneFormService.getPersonne(this.editForm);
    if (personne.id === null) {
      this.subscribeToSaveResponse(this.personneService.create(personne));
    } else {
      this.subscribeToSaveResponse(this.personneService.update(personne));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IPersonne>>): void {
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

  protected updateForm(personne: IPersonne): void {
    this.personne = personne;
    this.personneFormService.resetForm(this.editForm, personne);
  }
}
