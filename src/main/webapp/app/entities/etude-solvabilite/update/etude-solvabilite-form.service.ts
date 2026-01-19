import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEtudeSolvabilite, NewEtudeSolvabilite } from '../etude-solvabilite.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEtudeSolvabilite for edit and NewEtudeSolvabiliteFormGroupInput for create.
 */
type EtudeSolvabiliteFormGroupInput = IEtudeSolvabilite | PartialWithRequiredKeyOf<NewEtudeSolvabilite>;

type EtudeSolvabiliteFormDefaults = Pick<NewEtudeSolvabilite, 'id'>;

type EtudeSolvabiliteFormGroupContent = {
  id: FormControl<IEtudeSolvabilite['id'] | NewEtudeSolvabilite['id']>;
  userCreation: FormControl<IEtudeSolvabilite['userCreation']>;
  timeCreation: FormControl<IEtudeSolvabilite['timeCreation']>;
  dossier: FormControl<IEtudeSolvabilite['dossier']>;
};

export type EtudeSolvabiliteFormGroup = FormGroup<EtudeSolvabiliteFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EtudeSolvabiliteFormService {
  createEtudeSolvabiliteFormGroup(etudeSolvabilite?: EtudeSolvabiliteFormGroupInput): EtudeSolvabiliteFormGroup {
    const etudeSolvabiliteRawValue = {
      ...this.getFormDefaults(),
      ...(etudeSolvabilite ?? { id: null }),
    };
    return new FormGroup<EtudeSolvabiliteFormGroupContent>({
      id: new FormControl(
        { value: etudeSolvabiliteRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      userCreation: new FormControl(etudeSolvabiliteRawValue.userCreation),
      timeCreation: new FormControl(etudeSolvabiliteRawValue.timeCreation),
      dossier: new FormControl(etudeSolvabiliteRawValue.dossier),
    });
  }

  getEtudeSolvabilite(form: EtudeSolvabiliteFormGroup): IEtudeSolvabilite | NewEtudeSolvabilite {
    return form.getRawValue() as IEtudeSolvabilite | NewEtudeSolvabilite;
  }

  resetForm(form: EtudeSolvabiliteFormGroup, etudeSolvabilite: EtudeSolvabiliteFormGroupInput): void {
    const etudeSolvabiliteRawValue = { ...this.getFormDefaults(), ...etudeSolvabilite };
    form.reset({
      ...etudeSolvabiliteRawValue,
      id: { value: etudeSolvabiliteRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EtudeSolvabiliteFormDefaults {
    return {
      id: null,
    };
  }
}
