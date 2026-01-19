import dayjs from 'dayjs/esm';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { ProcedureNature } from 'app/entities/enumerations/procedure-nature.model';

export interface IProcedure {
  id: number;
  rang?: number | null;
  nature?: keyof typeof ProcedureNature | null;
  dateInit?: dayjs.Dayjs | null;
  dateSusp?: dayjs.Dayjs | null;
  dateCloture?: dayjs.Dayjs | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewProcedure = Omit<IProcedure, 'id'> & { id: null };
