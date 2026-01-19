import dayjs from 'dayjs/esm';

import { MotifVerif } from 'app/entities/enumerations/motif-verif.model';

export interface IVerification {
  id: number;
  motif?: keyof typeof MotifVerif | null;
  dateVerif?: dayjs.Dayjs | null;
  dateEligible?: dayjs.Dayjs | null;
  scoreVerif?: number | null;
  codeAgentVerif?: string | null;
  cdAgent?: string | null;
  userCreation?: string | null;
  timeCreation?: string | null;
  userMaj?: string | null;
  timeMaj?: string | null;
  numMaj?: number | null;
}

export type NewVerification = Omit<IVerification, 'id'> & { id: null };
