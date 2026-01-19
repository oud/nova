import dayjs from 'dayjs/esm';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { IPersonne } from 'app/entities/personne/personne.model';

export interface IInfosBancairesHisto {
  id: number;
  titulaireCompteDebite?: string | null;
  bic?: string | null;
  iban?: string | null;
  rumSepa?: string | null;
  dtSignatureSepa?: dayjs.Dayjs | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  dossier?: Pick<IDossier, 'id'> | null;
  personne?: Pick<IPersonne, 'id'> | null;
}

export type NewInfosBancairesHisto = Omit<IInfosBancairesHisto, 'id'> & { id: null };
