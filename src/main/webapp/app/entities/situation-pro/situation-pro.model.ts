import dayjs from 'dayjs/esm';

import { IPersonne } from 'app/entities/personne/personne.model';

export interface ISituationPro {
  id: number;
  dateDebut?: dayjs.Dayjs | null;
  dateFin?: dayjs.Dayjs | null;
  code?: string | null;
  commentaire?: string | null;
  idDebiteur?: number | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  debiteur?: Pick<IPersonne, 'id'> | null;
}

export type NewSituationPro = Omit<ISituationPro, 'id'> & { id: null };
