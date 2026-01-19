import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ISituationPro, NewSituationPro } from '../situation-pro.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ISituationPro for edit and NewSituationProFormGroupInput for create.
 */
type SituationProFormGroupInput = ISituationPro | PartialWithRequiredKeyOf<NewSituationPro>;

type SituationProFormDefaults = Pick<NewSituationPro, 'id'>;

type SituationProFormGroupContent = {
  id: FormControl<ISituationPro['id'] | NewSituationPro['id']>;
  dateDebut: FormControl<ISituationPro['dateDebut']>;
  dateFin: FormControl<ISituationPro['dateFin']>;
  code: FormControl<ISituationPro['code']>;
  commentaire: FormControl<ISituationPro['commentaire']>;
  idDebiteur: FormControl<ISituationPro['idDebiteur']>;
  cdAgent: FormControl<ISituationPro['cdAgent']>;
  userCreation: FormControl<ISituationPro['userCreation']>;
  timeCreation: FormControl<ISituationPro['timeCreation']>;
  userMaj: FormControl<ISituationPro['userMaj']>;
  timeMaj: FormControl<ISituationPro['timeMaj']>;
  numMaj: FormControl<ISituationPro['numMaj']>;
  debiteur: FormControl<ISituationPro['debiteur']>;
};

export type SituationProFormGroup = FormGroup<SituationProFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class SituationProFormService {
  createSituationProFormGroup(situationPro?: SituationProFormGroupInput): SituationProFormGroup {
    const situationProRawValue = {
      ...this.getFormDefaults(),
      ...(situationPro ?? { id: null }),
    };
    return new FormGroup<SituationProFormGroupContent>({
      id: new FormControl(
        { value: situationProRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      dateDebut: new FormControl(situationProRawValue.dateDebut),
      dateFin: new FormControl(situationProRawValue.dateFin),
      code: new FormControl(situationProRawValue.code),
      commentaire: new FormControl(situationProRawValue.commentaire),
      idDebiteur: new FormControl(situationProRawValue.idDebiteur),
      cdAgent: new FormControl(situationProRawValue.cdAgent),
      userCreation: new FormControl(situationProRawValue.userCreation),
      timeCreation: new FormControl(situationProRawValue.timeCreation),
      userMaj: new FormControl(situationProRawValue.userMaj),
      timeMaj: new FormControl(situationProRawValue.timeMaj),
      numMaj: new FormControl(situationProRawValue.numMaj),
      debiteur: new FormControl(situationProRawValue.debiteur),
    });
  }

  getSituationPro(form: SituationProFormGroup): ISituationPro | NewSituationPro {
    return form.getRawValue() as ISituationPro | NewSituationPro;
  }

  resetForm(form: SituationProFormGroup, situationPro: SituationProFormGroupInput): void {
    const situationProRawValue = { ...this.getFormDefaults(), ...situationPro };
    form.reset({
      ...situationProRawValue,
      id: { value: situationProRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): SituationProFormDefaults {
    return {
      id: null,
    };
  }
}
