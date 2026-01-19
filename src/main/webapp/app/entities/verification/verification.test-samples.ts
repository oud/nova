import dayjs from 'dayjs/esm';

import { IVerification, NewVerification } from './verification.model';

export const sampleWithRequiredData: IVerification = {
  id: 21340,
};

export const sampleWithPartialData: IVerification = {
  id: 30241,
  motif: 'VALIDE_NON_VERI',
  dateVerif: dayjs('2026-01-18'),
  dateEligible: dayjs('2026-01-18'),
  scoreVerif: 16552,
};

export const sampleWithFullData: IVerification = {
  id: 26686,
  motif: 'VALIDE',
  dateVerif: dayjs('2026-01-18'),
  dateEligible: dayjs('2026-01-19'),
  scoreVerif: 1553,
  codeAgentVerif: 'usually',
  cdAgent: 'yahoo',
  userCreation: 'down pear um',
  timeCreation: '23:03:00',
  userMaj: 'kiddingly machine appropriate',
  timeMaj: '21:49:00',
  numMaj: 22265,
};

export const sampleWithNewData: NewVerification = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
