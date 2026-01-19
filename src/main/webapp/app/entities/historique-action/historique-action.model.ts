import { IDemarche } from 'app/entities/demarche/demarche.model';
import { IDossier } from 'app/entities/dossier/dossier.model';
import { OrigineAction } from 'app/entities/enumerations/origine-action.model';

export interface IHistoriqueAction {
  id: number;
  codeOrga?: string | null;
  libelle?: string | null;
  detail?: string | null;
  valeurAv?: string | null;
  valeurAp?: string | null;
  date?: string | null;
  origine?: keyof typeof OrigineAction | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
  demarche?: Pick<IDemarche, 'id'> | null;
}

export type NewHistoriqueAction = Omit<IHistoriqueAction, 'id'> & { id: null };
