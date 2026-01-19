import dayjs from 'dayjs/esm';

import { ProcedureMotif } from 'app/entities/enumerations/procedure-motif.model';
import { ProcedureStatut } from 'app/entities/enumerations/procedure-statut.model';
import { IProcedure } from 'app/entities/procedure/procedure.model';

export interface IStatutProcedure {
  id: number;
  statut?: keyof typeof ProcedureStatut | null;
  motif?: keyof typeof ProcedureMotif | null;
  dateDebut?: dayjs.Dayjs | null;
  dateFin?: dayjs.Dayjs | null;
  commentaire?: string | null;
  motifDetailCloPro?: string | null;
  flagIfEnCours?: boolean | null;
  flagEnvoiCourrier?: boolean | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  procedure?: Pick<IProcedure, 'id'> | null;
}

export type NewStatutProcedure = Omit<IStatutProcedure, 'id'> & { id: null };
