import dayjs from 'dayjs/esm';

import { IMoisSolvabilite, NewMoisSolvabilite } from './mois-solvabilite.model';

export const sampleWithRequiredData: IMoisSolvabilite = {
  id: 25286,
};

export const sampleWithPartialData: IMoisSolvabilite = {
  id: 28325,
  timeCreation: '03:10:00',
  timeMaj: '04:12:00',
  numMaj: 9763,
};

export const sampleWithFullData: IMoisSolvabilite = {
  id: 12012,
  mois: dayjs('2026-01-18'),
  codeEtat: 'INS',
  cdAgent: 'toward',
  userCreation: 'on',
  timeCreation: '21:49:00',
  userMaj: 'nor gah circa',
  timeMaj: '17:54:00',
  numMaj: 5785,
};

export const sampleWithNewData: NewMoisSolvabilite = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
