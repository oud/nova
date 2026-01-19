import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IInfosBancairesHisto, NewInfosBancairesHisto } from '../infos-bancaires-histo.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInfosBancairesHisto for edit and NewInfosBancairesHistoFormGroupInput for create.
 */
type InfosBancairesHistoFormGroupInput = IInfosBancairesHisto | PartialWithRequiredKeyOf<NewInfosBancairesHisto>;

type InfosBancairesHistoFormDefaults = Pick<NewInfosBancairesHisto, 'id'>;

type InfosBancairesHistoFormGroupContent = {
  id: FormControl<IInfosBancairesHisto['id'] | NewInfosBancairesHisto['id']>;
  titulaireCompteDebite: FormControl<IInfosBancairesHisto['titulaireCompteDebite']>;
  bic: FormControl<IInfosBancairesHisto['bic']>;
  iban: FormControl<IInfosBancairesHisto['iban']>;
  rumSepa: FormControl<IInfosBancairesHisto['rumSepa']>;
  dtSignatureSepa: FormControl<IInfosBancairesHisto['dtSignatureSepa']>;
  userCreation: FormControl<IInfosBancairesHisto['userCreation']>;
  timeCreation: FormControl<IInfosBancairesHisto['timeCreation']>;
  dossier: FormControl<IInfosBancairesHisto['dossier']>;
  personne: FormControl<IInfosBancairesHisto['personne']>;
};

export type InfosBancairesHistoFormGroup = FormGroup<InfosBancairesHistoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InfosBancairesHistoFormService {
  createInfosBancairesHistoFormGroup(infosBancairesHisto?: InfosBancairesHistoFormGroupInput): InfosBancairesHistoFormGroup {
    const infosBancairesHistoRawValue = {
      ...this.getFormDefaults(),
      ...(infosBancairesHisto ?? { id: null }),
    };
    return new FormGroup<InfosBancairesHistoFormGroupContent>({
      id: new FormControl(
        { value: infosBancairesHistoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      titulaireCompteDebite: new FormControl(infosBancairesHistoRawValue.titulaireCompteDebite),
      bic: new FormControl(infosBancairesHistoRawValue.bic),
      iban: new FormControl(infosBancairesHistoRawValue.iban),
      rumSepa: new FormControl(infosBancairesHistoRawValue.rumSepa),
      dtSignatureSepa: new FormControl(infosBancairesHistoRawValue.dtSignatureSepa),
      userCreation: new FormControl(infosBancairesHistoRawValue.userCreation),
      timeCreation: new FormControl(infosBancairesHistoRawValue.timeCreation),
      dossier: new FormControl(infosBancairesHistoRawValue.dossier),
      personne: new FormControl(infosBancairesHistoRawValue.personne),
    });
  }

  getInfosBancairesHisto(form: InfosBancairesHistoFormGroup): IInfosBancairesHisto | NewInfosBancairesHisto {
    return form.getRawValue() as IInfosBancairesHisto | NewInfosBancairesHisto;
  }

  resetForm(form: InfosBancairesHistoFormGroup, infosBancairesHisto: InfosBancairesHistoFormGroupInput): void {
    const infosBancairesHistoRawValue = { ...this.getFormDefaults(), ...infosBancairesHisto };
    form.reset({
      ...infosBancairesHistoRawValue,
      id: { value: infosBancairesHistoRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): InfosBancairesHistoFormDefaults {
    return {
      id: null,
    };
  }
}
