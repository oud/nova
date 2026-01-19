import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IPersonne, NewPersonne } from '../personne.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPersonne for edit and NewPersonneFormGroupInput for create.
 */
type PersonneFormGroupInput = IPersonne | PartialWithRequiredKeyOf<NewPersonne>;

type PersonneFormDefaults = Pick<NewPersonne, 'id'>;

type PersonneFormGroupContent = {
  id: FormControl<IPersonne['id'] | NewPersonne['id']>;
  nir: FormControl<IPersonne['nir']>;
  cleNir: FormControl<IPersonne['cleNir']>;
  numAllocCristal: FormControl<IPersonne['numAllocCristal']>;
  numPersCristal: FormControl<IPersonne['numPersCristal']>;
  cdOrganisme: FormControl<IPersonne['cdOrganisme']>;
  typeOrganisme: FormControl<IPersonne['typeOrganisme']>;
  numInterneTiers: FormControl<IPersonne['numInterneTiers']>;
  numTiers: FormControl<IPersonne['numTiers']>;
  rangFonctionTiers: FormControl<IPersonne['rangFonctionTiers']>;
  dtdSitfam: FormControl<IPersonne['dtdSitfam']>;
  cdSitfam: FormControl<IPersonne['cdSitfam']>;
  cdNationalite: FormControl<IPersonne['cdNationalite']>;
  userMaj: FormControl<IPersonne['userMaj']>;
  timeMaj: FormControl<IPersonne['timeMaj']>;
  numMaj: FormControl<IPersonne['numMaj']>;
};

export type PersonneFormGroup = FormGroup<PersonneFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PersonneFormService {
  createPersonneFormGroup(personne?: PersonneFormGroupInput): PersonneFormGroup {
    const personneRawValue = {
      ...this.getFormDefaults(),
      ...(personne ?? { id: null }),
    };
    return new FormGroup<PersonneFormGroupContent>({
      id: new FormControl(
        { value: personneRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nir: new FormControl(personneRawValue.nir),
      cleNir: new FormControl(personneRawValue.cleNir),
      numAllocCristal: new FormControl(personneRawValue.numAllocCristal),
      numPersCristal: new FormControl(personneRawValue.numPersCristal),
      cdOrganisme: new FormControl(personneRawValue.cdOrganisme),
      typeOrganisme: new FormControl(personneRawValue.typeOrganisme),
      numInterneTiers: new FormControl(personneRawValue.numInterneTiers),
      numTiers: new FormControl(personneRawValue.numTiers),
      rangFonctionTiers: new FormControl(personneRawValue.rangFonctionTiers),
      dtdSitfam: new FormControl(personneRawValue.dtdSitfam),
      cdSitfam: new FormControl(personneRawValue.cdSitfam),
      cdNationalite: new FormControl(personneRawValue.cdNationalite),
      userMaj: new FormControl(personneRawValue.userMaj),
      timeMaj: new FormControl(personneRawValue.timeMaj),
      numMaj: new FormControl(personneRawValue.numMaj),
    });
  }

  getPersonne(form: PersonneFormGroup): IPersonne | NewPersonne {
    return form.getRawValue() as IPersonne | NewPersonne;
  }

  resetForm(form: PersonneFormGroup, personne: PersonneFormGroupInput): void {
    const personneRawValue = { ...this.getFormDefaults(), ...personne };
    form.reset({
      ...personneRawValue,
      id: { value: personneRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PersonneFormDefaults {
    return {
      id: null,
    };
  }
}
