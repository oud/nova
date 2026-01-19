import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IEcheancier, NewEcheancier } from '../echeancier.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEcheancier for edit and NewEcheancierFormGroupInput for create.
 */
type EcheancierFormGroupInput = IEcheancier | PartialWithRequiredKeyOf<NewEcheancier>;

type EcheancierFormDefaults = Pick<NewEcheancier, 'id' | 'premierVersement' | 'detteSupBMAF'>;

type EcheancierFormGroupContent = {
  id: FormControl<IEcheancier['id'] | NewEcheancier['id']>;
  montantRAV: FormControl<IEcheancier['montantRAV']>;
  montantPenalite: FormControl<IEcheancier['montantPenalite']>;
  montantRFG: FormControl<IEcheancier['montantRFG']>;
  codeMotif: FormControl<IEcheancier['codeMotif']>;
  typeRemboursement: FormControl<IEcheancier['typeRemboursement']>;
  codeMotifHorsDecret: FormControl<IEcheancier['codeMotifHorsDecret']>;
  premierVersement: FormControl<IEcheancier['premierVersement']>;
  detteSupBMAF: FormControl<IEcheancier['detteSupBMAF']>;
  timeCreationEcheancier: FormControl<IEcheancier['timeCreationEcheancier']>;
  userMaj: FormControl<IEcheancier['userMaj']>;
  timeMaj: FormControl<IEcheancier['timeMaj']>;
  numMaj: FormControl<IEcheancier['numMaj']>;
  penalite: FormControl<IEcheancier['penalite']>;
  etude: FormControl<IEcheancier['etude']>;
  procedure: FormControl<IEcheancier['procedure']>;
};

export type EcheancierFormGroup = FormGroup<EcheancierFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EcheancierFormService {
  createEcheancierFormGroup(echeancier?: EcheancierFormGroupInput): EcheancierFormGroup {
    const echeancierRawValue = {
      ...this.getFormDefaults(),
      ...(echeancier ?? { id: null }),
    };
    return new FormGroup<EcheancierFormGroupContent>({
      id: new FormControl(
        { value: echeancierRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      montantRAV: new FormControl(echeancierRawValue.montantRAV),
      montantPenalite: new FormControl(echeancierRawValue.montantPenalite),
      montantRFG: new FormControl(echeancierRawValue.montantRFG),
      codeMotif: new FormControl(echeancierRawValue.codeMotif),
      typeRemboursement: new FormControl(echeancierRawValue.typeRemboursement),
      codeMotifHorsDecret: new FormControl(echeancierRawValue.codeMotifHorsDecret),
      premierVersement: new FormControl(echeancierRawValue.premierVersement),
      detteSupBMAF: new FormControl(echeancierRawValue.detteSupBMAF),
      timeCreationEcheancier: new FormControl(echeancierRawValue.timeCreationEcheancier),
      userMaj: new FormControl(echeancierRawValue.userMaj),
      timeMaj: new FormControl(echeancierRawValue.timeMaj),
      numMaj: new FormControl(echeancierRawValue.numMaj),
      penalite: new FormControl(echeancierRawValue.penalite),
      etude: new FormControl(echeancierRawValue.etude),
      procedure: new FormControl(echeancierRawValue.procedure),
    });
  }

  getEcheancier(form: EcheancierFormGroup): IEcheancier | NewEcheancier {
    return form.getRawValue() as IEcheancier | NewEcheancier;
  }

  resetForm(form: EcheancierFormGroup, echeancier: EcheancierFormGroupInput): void {
    const echeancierRawValue = { ...this.getFormDefaults(), ...echeancier };
    form.reset({
      ...echeancierRawValue,
      id: { value: echeancierRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): EcheancierFormDefaults {
    return {
      id: null,
      premierVersement: false,
      detteSupBMAF: false,
    };
  }
}
