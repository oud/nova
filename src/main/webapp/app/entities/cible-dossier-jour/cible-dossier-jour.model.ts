import { IDossier } from 'app/entities/dossier/dossier.model';
import { CodeCible } from 'app/entities/enumerations/code-cible.model';

export interface ICibleDossierJour {
  id: number;
  code?: keyof typeof CodeCible | null;
  userMaj?: string | null;
  majDate?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewCibleDossierJour = Omit<ICibleDossierJour, 'id'> & { id: null };
