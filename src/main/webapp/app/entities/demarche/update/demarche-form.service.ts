import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDemarche, NewDemarche } from '../demarche.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDemarche for edit and NewDemarcheFormGroupInput for create.
 */
type DemarcheFormGroupInput = IDemarche | PartialWithRequiredKeyOf<NewDemarche>;

type DemarcheFormDefaults = Pick<NewDemarche, 'id'>;

type DemarcheFormGroupContent = {
  id: FormControl<IDemarche['id'] | NewDemarche['id']>;
  date: FormControl<IDemarche['date']>;
  numero: FormControl<IDemarche['numero']>;
  origine: FormControl<IDemarche['origine']>;
  statut: FormControl<IDemarche['statut']>;
  cdAgent: FormControl<IDemarche['cdAgent']>;
  userCreation: FormControl<IDemarche['userCreation']>;
  timeCreation: FormControl<IDemarche['timeCreation']>;
  userMaj: FormControl<IDemarche['userMaj']>;
  timeMaj: FormControl<IDemarche['timeMaj']>;
  numMaj: FormControl<IDemarche['numMaj']>;
  dossier: FormControl<IDemarche['dossier']>;
};

export type DemarcheFormGroup = FormGroup<DemarcheFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DemarcheFormService {
  createDemarcheFormGroup(demarche?: DemarcheFormGroupInput): DemarcheFormGroup {
    const demarcheRawValue = {
      ...this.getFormDefaults(),
      ...(demarche ?? { id: null }),
    };
    return new FormGroup<DemarcheFormGroupContent>({
      id: new FormControl(
        { value: demarcheRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      date: new FormControl(demarcheRawValue.date),
      numero: new FormControl(demarcheRawValue.numero),
      origine: new FormControl(demarcheRawValue.origine),
      statut: new FormControl(demarcheRawValue.statut),
      cdAgent: new FormControl(demarcheRawValue.cdAgent),
      userCreation: new FormControl(demarcheRawValue.userCreation),
      timeCreation: new FormControl(demarcheRawValue.timeCreation),
      userMaj: new FormControl(demarcheRawValue.userMaj),
      timeMaj: new FormControl(demarcheRawValue.timeMaj),
      numMaj: new FormControl(demarcheRawValue.numMaj),
      dossier: new FormControl(demarcheRawValue.dossier),
    });
  }

  getDemarche(form: DemarcheFormGroup): IDemarche | NewDemarche {
    return form.getRawValue() as IDemarche | NewDemarche;
  }

  resetForm(form: DemarcheFormGroup, demarche: DemarcheFormGroupInput): void {
    const demarcheRawValue = { ...this.getFormDefaults(), ...demarche };
    form.reset({
      ...demarcheRawValue,
      id: { value: demarcheRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): DemarcheFormDefaults {
    return {
      id: null,
    };
  }
}
