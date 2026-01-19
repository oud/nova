import dayjs from 'dayjs/esm';

import { IModePaiement, NewModePaiement } from './mode-paiement.model';

export const sampleWithRequiredData: IModePaiement = {
  id: 3291,
};

export const sampleWithPartialData: IModePaiement = {
  id: 11422,
  code: 'INCONNU',
  dateEffet: dayjs('2026-01-18'),
  userMaj: 'without',
  numMaj: 13492,
};

export const sampleWithFullData: IModePaiement = {
  id: 18626,
  code: 'VIREMENT',
  dateEffet: dayjs('2026-01-18'),
  userMaj: 'gee colossal what',
  timeMaj: '03:21:00',
  numMaj: 18944,
};

export const sampleWithNewData: NewModePaiement = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
