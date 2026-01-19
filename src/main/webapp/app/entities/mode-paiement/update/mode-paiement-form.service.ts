import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IModePaiement, NewModePaiement } from '../mode-paiement.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IModePaiement for edit and NewModePaiementFormGroupInput for create.
 */
type ModePaiementFormGroupInput = IModePaiement | PartialWithRequiredKeyOf<NewModePaiement>;

type ModePaiementFormDefaults = Pick<NewModePaiement, 'id'>;

type ModePaiementFormGroupContent = {
  id: FormControl<IModePaiement['id'] | NewModePaiement['id']>;
  code: FormControl<IModePaiement['code']>;
  dateEffet: FormControl<IModePaiement['dateEffet']>;
  userMaj: FormControl<IModePaiement['userMaj']>;
  timeMaj: FormControl<IModePaiement['timeMaj']>;
  numMaj: FormControl<IModePaiement['numMaj']>;
  dossier: FormControl<IModePaiement['dossier']>;
  procedure: FormControl<IModePaiement['procedure']>;
};

export type ModePaiementFormGroup = FormGroup<ModePaiementFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ModePaiementFormService {
  createModePaiementFormGroup(modePaiement?: ModePaiementFormGroupInput): ModePaiementFormGroup {
    const modePaiementRawValue = {
      ...this.getFormDefaults(),
      ...(modePaiement ?? { id: null }),
    };
    return new FormGroup<ModePaiementFormGroupContent>({
      id: new FormControl(
        { value: modePaiementRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      code: new FormControl(modePaiementRawValue.code),
      dateEffet: new FormControl(modePaiementRawValue.dateEffet),
      userMaj: new FormControl(modePaiementRawValue.userMaj),
      timeMaj: new FormControl(modePaiementRawValue.timeMaj),
      numMaj: new FormControl(modePaiementRawValue.numMaj),
      dossier: new FormControl(modePaiementRawValue.dossier),
      procedure: new FormControl(modePaiementRawValue.procedure),
    });
  }

  getModePaiement(form: ModePaiementFormGroup): IModePaiement | NewModePaiement {
    return form.getRawValue() as IModePaiement | NewModePaiement;
  }

  resetForm(form: ModePaiementFormGroup, modePaiement: ModePaiementFormGroupInput): void {
    const modePaiementRawValue = { ...this.getFormDefaults(), ...modePaiement };
    form.reset({
      ...modePaiementRawValue,
      id: { value: modePaiementRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): ModePaiementFormDefaults {
    return {
      id: null,
    };
  }
}
