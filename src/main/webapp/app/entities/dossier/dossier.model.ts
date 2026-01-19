import dayjs from 'dayjs/esm';

import { IPersonne } from 'app/entities/personne/personne.model';
import { IVerification } from 'app/entities/verification/verification.model';

export interface IDossier {
  id: number;
  numDossierNor?: string | null;
  numeroDossierGAIA?: string | null;
  identifiantGAIA?: number | null;
  dateReceptionNor?: dayjs.Dayjs | null;
  dateCreation?: dayjs.Dayjs | null;
  dateTraitement?: dayjs.Dayjs | null;
  validationDateNor?: string | null;
  codeOrga?: string | null;
  dosVerrou?: string | null;
  dateVerrou?: dayjs.Dayjs | null;
  dosEnAttente?: string | null;
  attentePA?: boolean | null;
  teRetroactif?: boolean | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  verification?: Pick<IVerification, 'id'> | null;
  debiteur?: Pick<IPersonne, 'id'> | null;
  creancier?: Pick<IPersonne, 'id'> | null;
}

export type NewDossier = Omit<IDossier, 'id'> & { id: null };
