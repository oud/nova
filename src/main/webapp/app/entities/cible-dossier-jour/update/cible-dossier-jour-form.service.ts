import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ICibleDossierJour, NewCibleDossierJour } from '../cible-dossier-jour.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICibleDossierJour for edit and NewCibleDossierJourFormGroupInput for create.
 */
type CibleDossierJourFormGroupInput = ICibleDossierJour | PartialWithRequiredKeyOf<NewCibleDossierJour>;

type CibleDossierJourFormDefaults = Pick<NewCibleDossierJour, 'id'>;

type CibleDossierJourFormGroupContent = {
  id: FormControl<ICibleDossierJour['id'] | NewCibleDossierJour['id']>;
  code: FormControl<ICibleDossierJour['code']>;
  userMaj: FormControl<ICibleDossierJour['userMaj']>;
  majDate: FormControl<ICibleDossierJour['majDate']>;
  numMaj: FormControl<ICibleDossierJour['numMaj']>;
  dossier: FormControl<ICibleDossierJour['dossier']>;
};

export type CibleDossierJourFormGroup = FormGroup<CibleDossierJourFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CibleDossierJourFormService {
  createCibleDossierJourFormGroup(cibleDossierJour?: CibleDossierJourFormGroupInput): CibleDossierJourFormGroup {
    const cibleDossierJourRawValue = {
      ...this.getFormDefaults(),
      ...(cibleDossierJour ?? { id: null }),
    };
    return new FormGroup<CibleDossierJourFormGroupContent>({
      id: new FormControl(
        { value: cibleDossierJourRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      code: new FormControl(cibleDossierJourRawValue.code),
      userMaj: new FormControl(cibleDossierJourRawValue.userMaj),
      majDate: new FormControl(cibleDossierJourRawValue.majDate),
      numMaj: new FormControl(cibleDossierJourRawValue.numMaj),
      dossier: new FormControl(cibleDossierJourRawValue.dossier),
    });
  }

  getCibleDossierJour(form: CibleDossierJourFormGroup): ICibleDossierJour | NewCibleDossierJour {
    return form.getRawValue() as ICibleDossierJour | NewCibleDossierJour;
  }

  resetForm(form: CibleDossierJourFormGroup, cibleDossierJour: CibleDossierJourFormGroupInput): void {
    const cibleDossierJourRawValue = { ...this.getFormDefaults(), ...cibleDossierJour };
    form.reset({
      ...cibleDossierJourRawValue,
      id: { value: cibleDossierJourRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): CibleDossierJourFormDefaults {
    return {
      id: null,
    };
  }
}
