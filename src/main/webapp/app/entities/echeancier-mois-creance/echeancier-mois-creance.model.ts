import { IEcheancierMois } from 'app/entities/echeancier-mois/echeancier-mois.model';

export interface IEcheancierMoisCreance {
  id: number;
  montantAttendu?: number | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  echeancierMois?: Pick<IEcheancierMois, 'id'> | null;
}

export type NewEcheancierMoisCreance = Omit<IEcheancierMoisCreance, 'id'> & { id: null };
