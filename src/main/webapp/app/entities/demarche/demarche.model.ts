import dayjs from 'dayjs/esm';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DemarcheStatut } from 'app/entities/enumerations/demarche-statut.model';
import { OrigineDemarche } from 'app/entities/enumerations/origine-demarche.model';

export interface IDemarche {
  id: number;
  date?: dayjs.Dayjs | null;
  numero?: string | null;
  origine?: keyof typeof OrigineDemarche | null;
  statut?: keyof typeof DemarcheStatut | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewDemarche = Omit<IDemarche, 'id'> & { id: null };
