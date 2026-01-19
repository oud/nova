import dayjs from 'dayjs/esm';

import { IEcheancierMois, NewEcheancierMois } from './echeancier-mois.model';

export const sampleWithRequiredData: IEcheancierMois = {
  id: 9547,
};

export const sampleWithPartialData: IEcheancierMois = {
  id: 8651,
  cdStatutActuel: 'PASSAGE_REC_FORCE',
  userMaj: 'chubby',
  timeMaj: '16:14:00',
  numMaj: 26454,
};

export const sampleWithFullData: IEcheancierMois = {
  id: 3893,
  mois: dayjs('2026-01-19'),
  creancesVisiblesRecouvrees: true,
  cdStatutActuel: 'ACTIF',
  userMaj: 'woot',
  timeMaj: '15:06:00',
  numMaj: 21784,
};

export const sampleWithNewData: NewEcheancierMois = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
