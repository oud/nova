import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierStatut } from 'app/entities/enumerations/dossier-statut.model';
import { StatutDossierMotif } from 'app/entities/enumerations/statut-dossier-motif.model';

export interface IStatutDossier {
  id: number;
  dateDebut?: string | null;
  dateFin?: string | null;
  codeStatut?: keyof typeof DossierStatut | null;
  motif?: keyof typeof StatutDossierMotif | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  dossier?: Pick<IDossier, 'id'> | null;
}

export type NewStatutDossier = Omit<IStatutDossier, 'id'> & { id: null };
