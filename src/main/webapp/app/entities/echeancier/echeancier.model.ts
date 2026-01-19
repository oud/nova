import { CodeMotifHorsDecret } from 'app/entities/enumerations/code-motif-hors-decret.model';
import { MotifDette } from 'app/entities/enumerations/motif-dette.model';
import { TypeRemboursement } from 'app/entities/enumerations/type-remboursement.model';
import { IEtudeSolvabilite } from 'app/entities/etude-solvabilite/etude-solvabilite.model';
import { IPenalite } from 'app/entities/penalite/penalite.model';
import { IProcedure } from 'app/entities/procedure/procedure.model';

export interface IEcheancier {
  id: number;
  montantRAV?: number | null;
  montantPenalite?: number | null;
  montantRFG?: number | null;
  codeMotif?: keyof typeof MotifDette | null;
  typeRemboursement?: keyof typeof TypeRemboursement | null;
  codeMotifHorsDecret?: keyof typeof CodeMotifHorsDecret | null;
  premierVersement?: boolean | null;
  detteSupBMAF?: boolean | null;
  timeCreationEcheancier?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
  penalite?: Pick<IPenalite, 'id'> | null;
  etude?: Pick<IEtudeSolvabilite, 'id'> | null;
  procedure?: Pick<IProcedure, 'id'> | null;
}

export type NewEcheancier = Omit<IEcheancier, 'id'> & { id: null };
