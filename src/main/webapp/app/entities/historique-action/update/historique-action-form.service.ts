import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IHistoriqueAction, NewHistoriqueAction } from '../historique-action.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IHistoriqueAction for edit and NewHistoriqueActionFormGroupInput for create.
 */
type HistoriqueActionFormGroupInput = IHistoriqueAction | PartialWithRequiredKeyOf<NewHistoriqueAction>;

type HistoriqueActionFormDefaults = Pick<NewHistoriqueAction, 'id'>;

type HistoriqueActionFormGroupContent = {
  id: FormControl<IHistoriqueAction['id'] | NewHistoriqueAction['id']>;
  codeOrga: FormControl<IHistoriqueAction['codeOrga']>;
  libelle: FormControl<IHistoriqueAction['libelle']>;
  detail: FormControl<IHistoriqueAction['detail']>;
  valeurAv: FormControl<IHistoriqueAction['valeurAv']>;
  valeurAp: FormControl<IHistoriqueAction['valeurAp']>;
  date: FormControl<IHistoriqueAction['date']>;
  origine: FormControl<IHistoriqueAction['origine']>;
  cdAgent: FormControl<IHistoriqueAction['cdAgent']>;
  userCreation: FormControl<IHistoriqueAction['userCreation']>;
  timeCreation: FormControl<IHistoriqueAction['timeCreation']>;
  userMaj: FormControl<IHistoriqueAction['userMaj']>;
  timeMaj: FormControl<IHistoriqueAction['timeMaj']>;
  numMaj: FormControl<IHistoriqueAction['numMaj']>;
  dossier: FormControl<IHistoriqueAction['dossier']>;
  demarche: FormControl<IHistoriqueAction['demarche']>;
};

export type HistoriqueActionFormGroup = FormGroup<HistoriqueActionFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class HistoriqueActionFormService {
  createHistoriqueActionFormGroup(historiqueAction?: HistoriqueActionFormGroupInput): HistoriqueActionFormGroup {
    const historiqueActionRawValue = {
      ...this.getFormDefaults(),
      ...(historiqueAction ?? { id: null }),
    };
    return new FormGroup<HistoriqueActionFormGroupContent>({
      id: new FormControl(
        { value: historiqueActionRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codeOrga: new FormControl(historiqueActionRawValue.codeOrga),
      libelle: new FormControl(historiqueActionRawValue.libelle),
      detail: new FormControl(historiqueActionRawValue.detail),
      valeurAv: new FormControl(historiqueActionRawValue.valeurAv),
      valeurAp: new FormControl(historiqueActionRawValue.valeurAp),
      date: new FormControl(historiqueActionRawValue.date),
      origine: new FormControl(historiqueActionRawValue.origine),
      cdAgent: new FormControl(historiqueActionRawValue.cdAgent),
      userCreation: new FormControl(historiqueActionRawValue.userCreation),
      timeCreation: new FormControl(historiqueActionRawValue.timeCreation),
      userMaj: new FormControl(historiqueActionRawValue.userMaj),
      timeMaj: new FormControl(historiqueActionRawValue.timeMaj),
      numMaj: new FormControl(historiqueActionRawValue.numMaj),
      dossier: new FormControl(historiqueActionRawValue.dossier),
      demarche: new FormControl(historiqueActionRawValue.demarche),
    });
  }

  getHistoriqueAction(form: HistoriqueActionFormGroup): IHistoriqueAction | NewHistoriqueAction {
    return form.getRawValue() as IHistoriqueAction | NewHistoriqueAction;
  }

  resetForm(form: HistoriqueActionFormGroup, historiqueAction: HistoriqueActionFormGroupInput): void {
    const historiqueActionRawValue = { ...this.getFormDefaults(), ...historiqueAction };
    form.reset({
      ...historiqueActionRawValue,
      id: { value: historiqueActionRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): HistoriqueActionFormDefaults {
    return {
      id: null,
    };
  }
}
