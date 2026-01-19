import dayjs from 'dayjs/esm';

import { OrganismeRattachement } from 'app/entities/enumerations/organisme-rattachement.model';

export interface IPersonne {
  id: number;
  nir?: string | null;
  cleNir?: string | null;
  numAllocCristal?: number | null;
  numPersCristal?: number | null;
  cdOrganisme?: string | null;
  typeOrganisme?: keyof typeof OrganismeRattachement | null;
  numInterneTiers?: number | null;
  numTiers?: number | null;
  rangFonctionTiers?: number | null;
  dtdSitfam?: dayjs.Dayjs | null;
  cdSitfam?: string | null;
  cdNationalite?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
}

export type NewPersonne = Omit<IPersonne, 'id'> & { id: null };
