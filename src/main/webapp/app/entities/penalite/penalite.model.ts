import dayjs from 'dayjs/esm';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { CodeMotifAnnulationPenalite } from 'app/entities/enumerations/code-motif-annulation-penalite.model';
import { CodeMotifRemisePenalite } from 'app/entities/enumerations/code-motif-remise-penalite.model';

export interface IPenalite {
  id: number;
  mtImplante?: number | null;
  mtRemise?: number | null;
  solde?: number | null;
  dtPenalite?: dayjs.Dayjs | null;
  dtLimite?: dayjs.Dayjs | null;
  dtRecours?: dayjs.Dayjs | null;
  motifRemise?: keyof typeof CodeMotifRemisePenalite | null;
  commentaireRemise?: string | null;
  dtDecisionRemise?: dayjs.Dayjs | null;
  accordRemise?: boolean | null;
  dtAnnulation?: dayjs.Dayjs | null;
  motifAnnulation?: keyof typeof CodeMotifAnnulationPenalite | null;
  commentaireAnnulation?: string | null;
  dtAnnulationRemise?: dayjs.Dayjs | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewPenalite = Omit<IPenalite, 'id'> & { id: null };
