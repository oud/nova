import dayjs from 'dayjs/esm';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { ModalitePaiement } from 'app/entities/enumerations/modalite-paiement.model';
import { IProcedure } from 'app/entities/procedure/procedure.model';

export interface IModePaiement {
  id: number;
  code?: keyof typeof ModalitePaiement | null;
  dateEffet?: dayjs.Dayjs | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
  procedure?: Pick<IProcedure, 'id'> | null;
}

export type NewModePaiement = Omit<IModePaiement, 'id'> & { id: null };
