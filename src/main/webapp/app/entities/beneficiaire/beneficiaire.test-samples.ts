import dayjs from 'dayjs/esm';

import { IBeneficiaire, NewBeneficiaire } from './beneficiaire.model';

export const sampleWithRequiredData: IBeneficiaire = {
  id: 15327,
};

export const sampleWithPartialData: IBeneficiaire = {
  id: 16733,
  montantBasePA: 30984.58,
  dateSortie: dayjs('2026-01-18'),
  numMaj: 16594,
};

export const sampleWithFullData: IBeneficiaire = {
  id: 22710,
  montantBasePA: 4138.63,
  dateSortie: dayjs('2026-01-18'),
  userMaj: 'vengeful',
  timeMaj: '22:20:00',
  numMaj: 12851,
};

export const sampleWithNewData: NewBeneficiaire = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
