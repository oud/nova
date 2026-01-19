import { IDossier } from 'app/entities/dossier/dossier.model';

export interface ITitreExecutoire {
  id: number;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewTitreExecutoire = Omit<ITitreExecutoire, 'id'> & { id: null };
