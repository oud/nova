import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IPenalite, NewPenalite } from '../penalite.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPenalite for edit and NewPenaliteFormGroupInput for create.
 */
type PenaliteFormGroupInput = IPenalite | PartialWithRequiredKeyOf<NewPenalite>;

type PenaliteFormDefaults = Pick<NewPenalite, 'id' | 'accordRemise'>;

type PenaliteFormGroupContent = {
  id: FormControl<IPenalite['id'] | NewPenalite['id']>;
  mtImplante: FormControl<IPenalite['mtImplante']>;
  mtRemise: FormControl<IPenalite['mtRemise']>;
  solde: FormControl<IPenalite['solde']>;
  dtPenalite: FormControl<IPenalite['dtPenalite']>;
  dtLimite: FormControl<IPenalite['dtLimite']>;
  dtRecours: FormControl<IPenalite['dtRecours']>;
  motifRemise: FormControl<IPenalite['motifRemise']>;
  commentaireRemise: FormControl<IPenalite['commentaireRemise']>;
  dtDecisionRemise: FormControl<IPenalite['dtDecisionRemise']>;
  accordRemise: FormControl<IPenalite['accordRemise']>;
  dtAnnulation: FormControl<IPenalite['dtAnnulation']>;
  motifAnnulation: FormControl<IPenalite['motifAnnulation']>;
  commentaireAnnulation: FormControl<IPenalite['commentaireAnnulation']>;
  dtAnnulationRemise: FormControl<IPenalite['dtAnnulationRemise']>;
  cdAgent: FormControl<IPenalite['cdAgent']>;
  userCreation: FormControl<IPenalite['userCreation']>;
  timeCreation: FormControl<IPenalite['timeCreation']>;
  userMaj: FormControl<IPenalite['userMaj']>;
  timeMaj: FormControl<IPenalite['timeMaj']>;
  numMaj: FormControl<IPenalite['numMaj']>;
  dossier: FormControl<IPenalite['dossier']>;
};

export type PenaliteFormGroup = FormGroup<PenaliteFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PenaliteFormService {
  createPenaliteFormGroup(penalite?: PenaliteFormGroupInput): PenaliteFormGroup {
    const penaliteRawValue = {
      ...this.getFormDefaults(),
      ...(penalite ?? { id: null }),
    };
    return new FormGroup<PenaliteFormGroupContent>({
      id: new FormControl(
        { value: penaliteRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      mtImplante: new FormControl(penaliteRawValue.mtImplante),
      mtRemise: new FormControl(penaliteRawValue.mtRemise),
      solde: new FormControl(penaliteRawValue.solde),
      dtPenalite: new FormControl(penaliteRawValue.dtPenalite),
      dtLimite: new FormControl(penaliteRawValue.dtLimite),
      dtRecours: new FormControl(penaliteRawValue.dtRecours),
      motifRemise: new FormControl(penaliteRawValue.motifRemise),
      commentaireRemise: new FormControl(penaliteRawValue.commentaireRemise),
      dtDecisionRemise: new FormControl(penaliteRawValue.dtDecisionRemise),
      accordRemise: new FormControl(penaliteRawValue.accordRemise),
      dtAnnulation: new FormControl(penaliteRawValue.dtAnnulation),
      motifAnnulation: new FormControl(penaliteRawValue.motifAnnulation),
      commentaireAnnulation: new FormControl(penaliteRawValue.commentaireAnnulation),
      dtAnnulationRemise: new FormControl(penaliteRawValue.dtAnnulationRemise),
      cdAgent: new FormControl(penaliteRawValue.cdAgent),
      userCreation: new FormControl(penaliteRawValue.userCreation),
      timeCreation: new FormControl(penaliteRawValue.timeCreation),
      userMaj: new FormControl(penaliteRawValue.userMaj),
      timeMaj: new FormControl(penaliteRawValue.timeMaj),
      numMaj: new FormControl(penaliteRawValue.numMaj),
      dossier: new FormControl(penaliteRawValue.dossier),
    });
  }

  getPenalite(form: PenaliteFormGroup): IPenalite | NewPenalite {
    return form.getRawValue() as IPenalite | NewPenalite;
  }

  resetForm(form: PenaliteFormGroup, penalite: PenaliteFormGroupInput): void {
    const penaliteRawValue = { ...this.getFormDefaults(), ...penalite };
    form.reset({
      ...penaliteRawValue,
      id: { value: penaliteRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): PenaliteFormDefaults {
    return {
      id: null,
      accordRemise: false,
    };
  }
}
