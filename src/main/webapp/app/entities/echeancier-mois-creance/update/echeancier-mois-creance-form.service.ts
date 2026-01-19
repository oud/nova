import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEcheancierMoisCreance, NewEcheancierMoisCreance } from '../echeancier-mois-creance.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEcheancierMoisCreance for edit and NewEcheancierMoisCreanceFormGroupInput for create.
 */
type EcheancierMoisCreanceFormGroupInput = IEcheancierMoisCreance | PartialWithRequiredKeyOf<NewEcheancierMoisCreance>;

type EcheancierMoisCreanceFormDefaults = Pick<NewEcheancierMoisCreance, 'id'>;

type EcheancierMoisCreanceFormGroupContent = {
  id: FormControl<IEcheancierMoisCreance['id'] | NewEcheancierMoisCreance['id']>;
  montantAttendu: FormControl<IEcheancierMoisCreance['montantAttendu']>;
  userCreation: FormControl<IEcheancierMoisCreance['userCreation']>;
  timeCreation: FormControl<IEcheancierMoisCreance['timeCreation']>;
  echeancierMois: FormControl<IEcheancierMoisCreance['echeancierMois']>;
};

export type EcheancierMoisCreanceFormGroup = FormGroup<EcheancierMoisCreanceFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EcheancierMoisCreanceFormService {
  createEcheancierMoisCreanceFormGroup(echeancierMoisCreance?: EcheancierMoisCreanceFormGroupInput): EcheancierMoisCreanceFormGroup {
    const echeancierMoisCreanceRawValue = {
      ...this.getFormDefaults(),
      ...(echeancierMoisCreance ?? { id: null }),
    };
    return new FormGroup<EcheancierMoisCreanceFormGroupContent>({
      id: new FormControl(
        { value: echeancierMoisCreanceRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      montantAttendu: new FormControl(echeancierMoisCreanceRawValue.montantAttendu),
      userCreation: new FormControl(echeancierMoisCreanceRawValue.userCreation),
      timeCreation: new FormControl(echeancierMoisCreanceRawValue.timeCreation),
      echeancierMois: new FormControl(echeancierMoisCreanceRawValue.echeancierMois),
    });
  }

  getEcheancierMoisCreance(form: EcheancierMoisCreanceFormGroup): IEcheancierMoisCreance | NewEcheancierMoisCreance {
    return form.getRawValue() as IEcheancierMoisCreance | NewEcheancierMoisCreance;
  }

  resetForm(form: EcheancierMoisCreanceFormGroup, echeancierMoisCreance: EcheancierMoisCreanceFormGroupInput): void {
    const echeancierMoisCreanceRawValue = { ...this.getFormDefaults(), ...echeancierMoisCreance };
    form.reset({
      ...echeancierMoisCreanceRawValue,
      id: { value: echeancierMoisCreanceRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EcheancierMoisCreanceFormDefaults {
    return {
      id: null,
    };
  }
}
