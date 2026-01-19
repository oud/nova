import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IProcedure, NewProcedure } from '../procedure.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProcedure for edit and NewProcedureFormGroupInput for create.
 */
type ProcedureFormGroupInput = IProcedure | PartialWithRequiredKeyOf<NewProcedure>;

type ProcedureFormDefaults = Pick<NewProcedure, 'id'>;

type ProcedureFormGroupContent = {
  id: FormControl<IProcedure['id'] | NewProcedure['id']>;
  rang: FormControl<IProcedure['rang']>;
  nature: FormControl<IProcedure['nature']>;
  dateInit: FormControl<IProcedure['dateInit']>;
  dateSusp: FormControl<IProcedure['dateSusp']>;
  dateCloture: FormControl<IProcedure['dateCloture']>;
  userMaj: FormControl<IProcedure['userMaj']>;
  timeMaj: FormControl<IProcedure['timeMaj']>;
  numMaj: FormControl<IProcedure['numMaj']>;
  dossier: FormControl<IProcedure['dossier']>;
};

export type ProcedureFormGroup = FormGroup<ProcedureFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ProcedureFormService {
  createProcedureFormGroup(procedure?: ProcedureFormGroupInput): ProcedureFormGroup {
    const procedureRawValue = {
      ...this.getFormDefaults(),
      ...(procedure ?? { id: null }),
    };
    return new FormGroup<ProcedureFormGroupContent>({
      id: new FormControl(
        { value: procedureRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      rang: new FormControl(procedureRawValue.rang),
      nature: new FormControl(procedureRawValue.nature),
      dateInit: new FormControl(procedureRawValue.dateInit),
      dateSusp: new FormControl(procedureRawValue.dateSusp),
      dateCloture: new FormControl(procedureRawValue.dateCloture),
      userMaj: new FormControl(procedureRawValue.userMaj),
      timeMaj: new FormControl(procedureRawValue.timeMaj),
      numMaj: new FormControl(procedureRawValue.numMaj),
      dossier: new FormControl(procedureRawValue.dossier),
    });
  }

  getProcedure(form: ProcedureFormGroup): IProcedure | NewProcedure {
    return form.getRawValue() as IProcedure | NewProcedure;
  }

  resetForm(form: ProcedureFormGroup, procedure: ProcedureFormGroupInput): void {
    const procedureRawValue = { ...this.getFormDefaults(), ...procedure };
    form.reset({
      ...procedureRawValue,
      id: { value: procedureRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): ProcedureFormDefaults {
    return {
      id: null,
    };
  }
}
