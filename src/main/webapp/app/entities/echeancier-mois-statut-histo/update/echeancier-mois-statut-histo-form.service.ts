import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEcheancierMoisStatutHisto, NewEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEcheancierMoisStatutHisto for edit and NewEcheancierMoisStatutHistoFormGroupInput for create.
 */
type EcheancierMoisStatutHistoFormGroupInput = IEcheancierMoisStatutHisto | PartialWithRequiredKeyOf<NewEcheancierMoisStatutHisto>;

type EcheancierMoisStatutHistoFormDefaults = Pick<NewEcheancierMoisStatutHisto, 'id'>;

type EcheancierMoisStatutHistoFormGroupContent = {
  id: FormControl<IEcheancierMoisStatutHisto['id'] | NewEcheancierMoisStatutHisto['id']>;
  cdStatut: FormControl<IEcheancierMoisStatutHisto['cdStatut']>;
  userCreation: FormControl<IEcheancierMoisStatutHisto['userCreation']>;
};

export type EcheancierMoisStatutHistoFormGroup = FormGroup<EcheancierMoisStatutHistoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EcheancierMoisStatutHistoFormService {
  createEcheancierMoisStatutHistoFormGroup(
    echeancierMoisStatutHisto?: EcheancierMoisStatutHistoFormGroupInput,
  ): EcheancierMoisStatutHistoFormGroup {
    const echeancierMoisStatutHistoRawValue = {
      ...this.getFormDefaults(),
      ...(echeancierMoisStatutHisto ?? { id: null }),
    };
    return new FormGroup<EcheancierMoisStatutHistoFormGroupContent>({
      id: new FormControl(
        { value: echeancierMoisStatutHistoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      cdStatut: new FormControl(echeancierMoisStatutHistoRawValue.cdStatut),
      userCreation: new FormControl(echeancierMoisStatutHistoRawValue.userCreation),
    });
  }

  getEcheancierMoisStatutHisto(form: EcheancierMoisStatutHistoFormGroup): IEcheancierMoisStatutHisto | NewEcheancierMoisStatutHisto {
    return form.getRawValue() as IEcheancierMoisStatutHisto | NewEcheancierMoisStatutHisto;
  }

  resetForm(form: EcheancierMoisStatutHistoFormGroup, echeancierMoisStatutHisto: EcheancierMoisStatutHistoFormGroupInput): void {
    const echeancierMoisStatutHistoRawValue = { ...this.getFormDefaults(), ...echeancierMoisStatutHisto };
    form.reset({
      ...echeancierMoisStatutHistoRawValue,
      id: { value: echeancierMoisStatutHistoRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EcheancierMoisStatutHistoFormDefaults {
    return {
      id: null,
    };
  }
}
