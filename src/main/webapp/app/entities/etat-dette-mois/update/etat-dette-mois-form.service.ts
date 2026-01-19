import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEtatDetteMois, NewEtatDetteMois } from '../etat-dette-mois.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEtatDetteMois for edit and NewEtatDetteMoisFormGroupInput for create.
 */
type EtatDetteMoisFormGroupInput = IEtatDetteMois | PartialWithRequiredKeyOf<NewEtatDetteMois>;

type EtatDetteMoisFormDefaults = Pick<NewEtatDetteMois, 'id' | 'asfrSaisie'>;

type EtatDetteMoisFormGroupContent = {
  id: FormControl<IEtatDetteMois['id'] | NewEtatDetteMois['id']>;
  mois: FormControl<IEtatDetteMois['mois']>;
  montantPADu: FormControl<IEtatDetteMois['montantPADu']>;
  montantPAVerse: FormControl<IEtatDetteMois['montantPAVerse']>;
  montantASFR: FormControl<IEtatDetteMois['montantASFR']>;
  asfrSaisie: FormControl<IEtatDetteMois['asfrSaisie']>;
  userMaj: FormControl<IEtatDetteMois['userMaj']>;
  timeMaj: FormControl<IEtatDetteMois['timeMaj']>;
  numMaj: FormControl<IEtatDetteMois['numMaj']>;
  echeancier: FormControl<IEtatDetteMois['echeancier']>;
  dossier: FormControl<IEtatDetteMois['dossier']>;
};

export type EtatDetteMoisFormGroup = FormGroup<EtatDetteMoisFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EtatDetteMoisFormService {
  createEtatDetteMoisFormGroup(etatDetteMois?: EtatDetteMoisFormGroupInput): EtatDetteMoisFormGroup {
    const etatDetteMoisRawValue = {
      ...this.getFormDefaults(),
      ...(etatDetteMois ?? { id: null }),
    };
    return new FormGroup<EtatDetteMoisFormGroupContent>({
      id: new FormControl(
        { value: etatDetteMoisRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      mois: new FormControl(etatDetteMoisRawValue.mois),
      montantPADu: new FormControl(etatDetteMoisRawValue.montantPADu),
      montantPAVerse: new FormControl(etatDetteMoisRawValue.montantPAVerse),
      montantASFR: new FormControl(etatDetteMoisRawValue.montantASFR),
      asfrSaisie: new FormControl(etatDetteMoisRawValue.asfrSaisie),
      userMaj: new FormControl(etatDetteMoisRawValue.userMaj),
      timeMaj: new FormControl(etatDetteMoisRawValue.timeMaj),
      numMaj: new FormControl(etatDetteMoisRawValue.numMaj),
      echeancier: new FormControl(etatDetteMoisRawValue.echeancier),
      dossier: new FormControl(etatDetteMoisRawValue.dossier),
    });
  }

  getEtatDetteMois(form: EtatDetteMoisFormGroup): IEtatDetteMois | NewEtatDetteMois {
    return form.getRawValue() as IEtatDetteMois | NewEtatDetteMois;
  }

  resetForm(form: EtatDetteMoisFormGroup, etatDetteMois: EtatDetteMoisFormGroupInput): void {
    const etatDetteMoisRawValue = { ...this.getFormDefaults(), ...etatDetteMois };
    form.reset({
      ...etatDetteMoisRawValue,
      id: { value: etatDetteMoisRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EtatDetteMoisFormDefaults {
    return {
      id: null,
      asfrSaisie: false,
    };
  }
}
