import dayjs from 'dayjs/esm';

import { IProcedure, NewProcedure } from './procedure.model';

export const sampleWithRequiredData: IProcedure = {
  id: 25631,
};

export const sampleWithPartialData: IProcedure = {
  id: 347,
  rang: 29605,
  dateInit: dayjs('2026-01-19'),
  dateSusp: dayjs('2026-01-19'),
  dateCloture: dayjs('2026-01-18'),
  timeMaj: '09:56:00',
};

export const sampleWithFullData: IProcedure = {
  id: 10736,
  rang: 30704,
  nature: 'PAIEMENT_DIRECT',
  dateInit: dayjs('2026-01-18'),
  dateSusp: dayjs('2026-01-18'),
  dateCloture: dayjs('2026-01-19'),
  userMaj: 'aircraft reasoning bug',
  timeMaj: '03:36:00',
  numMaj: 14702,
};

export const sampleWithNewData: NewProcedure = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
