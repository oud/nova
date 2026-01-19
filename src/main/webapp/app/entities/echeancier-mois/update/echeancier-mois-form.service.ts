import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEcheancierMois, NewEcheancierMois } from '../echeancier-mois.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEcheancierMois for edit and NewEcheancierMoisFormGroupInput for create.
 */
type EcheancierMoisFormGroupInput = IEcheancierMois | PartialWithRequiredKeyOf<NewEcheancierMois>;

type EcheancierMoisFormDefaults = Pick<NewEcheancierMois, 'id' | 'creancesVisiblesRecouvrees'>;

type EcheancierMoisFormGroupContent = {
  id: FormControl<IEcheancierMois['id'] | NewEcheancierMois['id']>;
  mois: FormControl<IEcheancierMois['mois']>;
  creancesVisiblesRecouvrees: FormControl<IEcheancierMois['creancesVisiblesRecouvrees']>;
  cdStatutActuel: FormControl<IEcheancierMois['cdStatutActuel']>;
  userMaj: FormControl<IEcheancierMois['userMaj']>;
  timeMaj: FormControl<IEcheancierMois['timeMaj']>;
  numMaj: FormControl<IEcheancierMois['numMaj']>;
  echeancier: FormControl<IEcheancierMois['echeancier']>;
};

export type EcheancierMoisFormGroup = FormGroup<EcheancierMoisFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EcheancierMoisFormService {
  createEcheancierMoisFormGroup(echeancierMois?: EcheancierMoisFormGroupInput): EcheancierMoisFormGroup {
    const echeancierMoisRawValue = {
      ...this.getFormDefaults(),
      ...(echeancierMois ?? { id: null }),
    };
    return new FormGroup<EcheancierMoisFormGroupContent>({
      id: new FormControl(
        { value: echeancierMoisRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      mois: new FormControl(echeancierMoisRawValue.mois),
      creancesVisiblesRecouvrees: new FormControl(echeancierMoisRawValue.creancesVisiblesRecouvrees),
      cdStatutActuel: new FormControl(echeancierMoisRawValue.cdStatutActuel),
      userMaj: new FormControl(echeancierMoisRawValue.userMaj),
      timeMaj: new FormControl(echeancierMoisRawValue.timeMaj),
      numMaj: new FormControl(echeancierMoisRawValue.numMaj),
      echeancier: new FormControl(echeancierMoisRawValue.echeancier),
    });
  }

  getEcheancierMois(form: EcheancierMoisFormGroup): IEcheancierMois | NewEcheancierMois {
    return form.getRawValue() as IEcheancierMois | NewEcheancierMois;
  }

  resetForm(form: EcheancierMoisFormGroup, echeancierMois: EcheancierMoisFormGroupInput): void {
    const echeancierMoisRawValue = { ...this.getFormDefaults(), ...echeancierMois };
    form.reset({
      ...echeancierMoisRawValue,
      id: { value: echeancierMoisRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EcheancierMoisFormDefaults {
    return {
      id: null,
      creancesVisiblesRecouvrees: false,
    };
  }
}
