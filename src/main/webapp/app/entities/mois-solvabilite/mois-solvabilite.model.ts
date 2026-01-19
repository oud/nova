import dayjs from 'dayjs/esm';

import { CodeEtatSolvabilite } from 'app/entities/enumerations/code-etat-solvabilite.model';
import { IEtudeSolvabilite } from 'app/entities/etude-solvabilite/etude-solvabilite.model';

export interface IMoisSolvabilite {
  id: number;
  mois?: dayjs.Dayjs | null;
  codeEtat?: keyof typeof CodeEtatSolvabilite | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  etudeSolvabilite?: Pick<IEtudeSolvabilite, 'id'> | null;
}

export type NewMoisSolvabilite = Omit<IMoisSolvabilite, 'id'> & { id: null };
