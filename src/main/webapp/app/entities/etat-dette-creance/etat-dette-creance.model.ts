import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { TypeCreance } from 'app/entities/enumerations/type-creance.model';

export interface IEtatDetteCreance {
  id: number;
  typeCreance?: keyof typeof TypeCreance | null;
  montantRecouvreInitial?: number | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  echeancier?: Pick<IEcheancier, 'id'> | null;
}

export type NewEtatDetteCreance = Omit<IEtatDetteCreance, 'id'> & { id: null };
