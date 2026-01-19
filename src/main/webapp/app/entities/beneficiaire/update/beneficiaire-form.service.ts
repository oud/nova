import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IBeneficiaire, NewBeneficiaire } from '../beneficiaire.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IBeneficiaire for edit and NewBeneficiaireFormGroupInput for create.
 */
type BeneficiaireFormGroupInput = IBeneficiaire | PartialWithRequiredKeyOf<NewBeneficiaire>;

type BeneficiaireFormDefaults = Pick<NewBeneficiaire, 'id'>;

type BeneficiaireFormGroupContent = {
  id: FormControl<IBeneficiaire['id'] | NewBeneficiaire['id']>;
  montantBasePA: FormControl<IBeneficiaire['montantBasePA']>;
  dateSortie: FormControl<IBeneficiaire['dateSortie']>;
  userMaj: FormControl<IBeneficiaire['userMaj']>;
  timeMaj: FormControl<IBeneficiaire['timeMaj']>;
  numMaj: FormControl<IBeneficiaire['numMaj']>;
  titreExecutoire: FormControl<IBeneficiaire['titreExecutoire']>;
  personne: FormControl<IBeneficiaire['personne']>;
};

export type BeneficiaireFormGroup = FormGroup<BeneficiaireFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class BeneficiaireFormService {
  createBeneficiaireFormGroup(beneficiaire?: BeneficiaireFormGroupInput): BeneficiaireFormGroup {
    const beneficiaireRawValue = {
      ...this.getFormDefaults(),
      ...(beneficiaire ?? { id: null }),
    };
    return new FormGroup<BeneficiaireFormGroupContent>({
      id: new FormControl(
        { value: beneficiaireRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      montantBasePA: new FormControl(beneficiaireRawValue.montantBasePA),
      dateSortie: new FormControl(beneficiaireRawValue.dateSortie),
      userMaj: new FormControl(beneficiaireRawValue.userMaj),
      timeMaj: new FormControl(beneficiaireRawValue.timeMaj),
      numMaj: new FormControl(beneficiaireRawValue.numMaj),
      titreExecutoire: new FormControl(beneficiaireRawValue.titreExecutoire),
      personne: new FormControl(beneficiaireRawValue.personne),
    });
  }

  getBeneficiaire(form: BeneficiaireFormGroup): IBeneficiaire | NewBeneficiaire {
    return form.getRawValue() as IBeneficiaire | NewBeneficiaire;
  }

  resetForm(form: BeneficiaireFormGroup, beneficiaire: BeneficiaireFormGroupInput): void {
    const beneficiaireRawValue = { ...this.getFormDefaults(), ...beneficiaire };
    form.reset({
      ...beneficiaireRawValue,
      id: { value: beneficiaireRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): BeneficiaireFormDefaults {
    return {
      id: null,
    };
  }
}
