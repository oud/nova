import dayjs from 'dayjs/esm';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { IEcheancier } from 'app/entities/echeancier/echeancier.model';

export interface IEtatDetteMois {
  id: number;
  mois?: dayjs.Dayjs | null;
  montantPADu?: number | null;
  montantPAVerse?: number | null;
  montantASFR?: number | null;
  asfrSaisie?: boolean | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  echeancier?: Pick<IEcheancier, 'id'> | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewEtatDetteMois = Omit<IEtatDetteMois, 'id'> & { id: null };
