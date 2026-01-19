import dayjs from 'dayjs/esm';

import { IDemarche, NewDemarche } from './demarche.model';

export const sampleWithRequiredData: IDemarche = {
  id: 10840,
};

export const sampleWithPartialData: IDemarche = {
  id: 21889,
  userCreation: 'dramatic',
  timeCreation: '06:53:00',
  userMaj: 'horst ectoderm yuck',
  timeMaj: '19:14:00',
  numMaj: 22863,
};

export const sampleWithFullData: IDemarche = {
  id: 31885,
  date: dayjs('2026-01-19'),
  numero: 'scowl pupil',
  origine: 'IF_SEULE',
  statut: 'A_TRAITER',
  cdAgent: 'frantically',
  userCreation: 'blink before worse',
  timeCreation: '12:40:00',
  userMaj: 'towards likewise valuable',
  timeMaj: '19:49:00',
  numMaj: 11148,
};

export const sampleWithNewData: NewDemarche = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
