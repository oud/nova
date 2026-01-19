import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IStatutDossier, NewStatutDossier } from '../statut-dossier.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IStatutDossier for edit and NewStatutDossierFormGroupInput for create.
 */
type StatutDossierFormGroupInput = IStatutDossier | PartialWithRequiredKeyOf<NewStatutDossier>;

type StatutDossierFormDefaults = Pick<NewStatutDossier, 'id'>;

type StatutDossierFormGroupContent = {
  id: FormControl<IStatutDossier['id'] | NewStatutDossier['id']>;
  dateDebut: FormControl<IStatutDossier['dateDebut']>;
  dateFin: FormControl<IStatutDossier['dateFin']>;
  codeStatut: FormControl<IStatutDossier['codeStatut']>;
  motif: FormControl<IStatutDossier['motif']>;
  cdAgent: FormControl<IStatutDossier['cdAgent']>;
  userCreation: FormControl<IStatutDossier['userCreation']>;
  timeCreation: FormControl<IStatutDossier['timeCreation']>;
  userMaj: FormControl<IStatutDossier['userMaj']>;
  timeMaj: FormControl<IStatutDossier['timeMaj']>;
  numMaj: FormControl<IStatutDossier['numMaj']>;
  dossier: FormControl<IStatutDossier['dossier']>;
};

export type StatutDossierFormGroup = FormGroup<StatutDossierFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class StatutDossierFormService {
  createStatutDossierFormGroup(statutDossier?: StatutDossierFormGroupInput): StatutDossierFormGroup {
    const statutDossierRawValue = {
      ...this.getFormDefaults(),
      ...(statutDossier ?? { id: null }),
    };
    return new FormGroup<StatutDossierFormGroupContent>({
      id: new FormControl(
        { value: statutDossierRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      dateDebut: new FormControl(statutDossierRawValue.dateDebut),
      dateFin: new FormControl(statutDossierRawValue.dateFin),
      codeStatut: new FormControl(statutDossierRawValue.codeStatut),
      motif: new FormControl(statutDossierRawValue.motif),
      cdAgent: new FormControl(statutDossierRawValue.cdAgent),
      userCreation: new FormControl(statutDossierRawValue.userCreation),
      timeCreation: new FormControl(statutDossierRawValue.timeCreation),
      userMaj: new FormControl(statutDossierRawValue.userMaj),
      timeMaj: new FormControl(statutDossierRawValue.timeMaj),
      numMaj: new FormControl(statutDossierRawValue.numMaj),
      dossier: new FormControl(statutDossierRawValue.dossier),
    });
  }

  getStatutDossier(form: StatutDossierFormGroup): IStatutDossier | NewStatutDossier {
    return form.getRawValue() as IStatutDossier | NewStatutDossier;
  }

  resetForm(form: StatutDossierFormGroup, statutDossier: StatutDossierFormGroupInput): void {
    const statutDossierRawValue = { ...this.getFormDefaults(), ...statutDossier };
    form.reset({
      ...statutDossierRawValue,
      id: { value: statutDossierRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): StatutDossierFormDefaults {
    return {
      id: null,
    };
  }
}
