import dayjs from 'dayjs/esm';

import { IPenalite, NewPenalite } from './penalite.model';

export const sampleWithRequiredData: IPenalite = {
  id: 10434,
};

export const sampleWithPartialData: IPenalite = {
  id: 6576,
  mtImplante: 5373.08,
  dtPenalite: dayjs('2026-01-18'),
  dtRecours: dayjs('2026-01-18'),
  commentaireRemise: 'deserted once',
  dtDecisionRemise: dayjs('2026-01-18'),
  motifAnnulation: 'ABDN_CREANCE',
  commentaireAnnulation: 'little',
  cdAgent: 'once positively',
  timeMaj: '13:46:00',
  numMaj: 6190,
};

export const sampleWithFullData: IPenalite = {
  id: 27042,
  mtImplante: 19937.16,
  mtRemise: 17601.9,
  solde: 19850.87,
  dtPenalite: dayjs('2026-01-18'),
  dtLimite: dayjs('2026-01-19'),
  dtRecours: dayjs('2026-01-18'),
  motifRemise: 'RESS_INSUFF',
  commentaireRemise: 'woot',
  dtDecisionRemise: dayjs('2026-01-19'),
  accordRemise: false,
  dtAnnulation: dayjs('2026-01-18'),
  motifAnnulation: 'DECES_ENFANT',
  commentaireAnnulation: 'yet unruly sans',
  dtAnnulationRemise: dayjs('2026-01-18'),
  cdAgent: 'minus deprave duh',
  userCreation: 'hungrily',
  timeCreation: '20:38:00',
  userMaj: 'absent',
  timeMaj: '09:36:00',
  numMaj: 26999,
};

export const sampleWithNewData: NewPenalite = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
