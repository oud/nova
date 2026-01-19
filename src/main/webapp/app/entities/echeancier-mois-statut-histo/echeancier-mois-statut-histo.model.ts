import { StatutEcheancierMois } from 'app/entities/enumerations/statut-echeancier-mois.model';

export interface IEcheancierMoisStatutHisto {
  id: number;
  cdStatut?: keyof typeof StatutEcheancierMois | null;
  userCreation?: string | null;
}

export type NewEcheancierMoisStatutHisto = Omit<IEcheancierMoisStatutHisto, 'id'> & { id: null };
