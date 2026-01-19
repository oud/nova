import dayjs from 'dayjs/esm';

import { IEtatDetteMois, NewEtatDetteMois } from './etat-dette-mois.model';

export const sampleWithRequiredData: IEtatDetteMois = {
  id: 28420,
};

export const sampleWithPartialData: IEtatDetteMois = {
  id: 27044,
  mois: dayjs('2026-01-18'),
  montantPAVerse: 11182.81,
  asfrSaisie: false,
  timeMaj: '01:13:00',
  numMaj: 27764,
};

export const sampleWithFullData: IEtatDetteMois = {
  id: 30266,
  mois: dayjs('2026-01-18'),
  montantPADu: 27412.01,
  montantPAVerse: 12291.07,
  montantASFR: 29701.77,
  asfrSaisie: true,
  userMaj: 'implode',
  timeMaj: '05:09:00',
  numMaj: 28534,
};

export const sampleWithNewData: NewEtatDetteMois = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
