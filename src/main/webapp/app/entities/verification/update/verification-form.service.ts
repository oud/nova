import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IVerification, NewVerification } from '../verification.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IVerification for edit and NewVerificationFormGroupInput for create.
 */
type VerificationFormGroupInput = IVerification | PartialWithRequiredKeyOf<NewVerification>;

type VerificationFormDefaults = Pick<NewVerification, 'id'>;

type VerificationFormGroupContent = {
  id: FormControl<IVerification['id'] | NewVerification['id']>;
  motif: FormControl<IVerification['motif']>;
  dateVerif: FormControl<IVerification['dateVerif']>;
  dateEligible: FormControl<IVerification['dateEligible']>;
  scoreVerif: FormControl<IVerification['scoreVerif']>;
  codeAgentVerif: FormControl<IVerification['codeAgentVerif']>;
  cdAgent: FormControl<IVerification['cdAgent']>;
  userCreation: FormControl<IVerification['userCreation']>;
  timeCreation: FormControl<IVerification['timeCreation']>;
  userMaj: FormControl<IVerification['userMaj']>;
  timeMaj: FormControl<IVerification['timeMaj']>;
  numMaj: FormControl<IVerification['numMaj']>;
};

export type VerificationFormGroup = FormGroup<VerificationFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class VerificationFormService {
  createVerificationFormGroup(verification?: VerificationFormGroupInput): VerificationFormGroup {
    const verificationRawValue = {
      ...this.getFormDefaults(),
      ...(verification ?? { id: null }),
    };
    return new FormGroup<VerificationFormGroupContent>({
      id: new FormControl(
        { value: verificationRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      motif: new FormControl(verificationRawValue.motif),
      dateVerif: new FormControl(verificationRawValue.dateVerif),
      dateEligible: new FormControl(verificationRawValue.dateEligible),
      scoreVerif: new FormControl(verificationRawValue.scoreVerif),
      codeAgentVerif: new FormControl(verificationRawValue.codeAgentVerif),
      cdAgent: new FormControl(verificationRawValue.cdAgent),
      userCreation: new FormControl(verificationRawValue.userCreation),
      timeCreation: new FormControl(verificationRawValue.timeCreation),
      userMaj: new FormControl(verificationRawValue.userMaj),
      timeMaj: new FormControl(verificationRawValue.timeMaj),
      numMaj: new FormControl(verificationRawValue.numMaj),
    });
  }

  getVerification(form: VerificationFormGroup): IVerification | NewVerification {
    return form.getRawValue() as IVerification | NewVerification;
  }

  resetForm(form: VerificationFormGroup, verification: VerificationFormGroupInput): void {
    const verificationRawValue = { ...this.getFormDefaults(), ...verification };
    form.reset({
      ...verificationRawValue,
      id: { value: verificationRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): VerificationFormDefaults {
    return {
      id: null,
    };
  }
}
