import dayjs from 'dayjs/esm';

import { IDossier, NewDossier } from './dossier.model';

export const sampleWithRequiredData: IDossier = {
  id: 6332,
};

export const sampleWithPartialData: IDossier = {
  id: 10153,
  dosVerrou: 'reasoning',
  teRetroactif: false,
  userCreation: 'advanced',
  timeCreation: '20:30:00',
  timeMaj: '14:49:00',
};

export const sampleWithFullData: IDossier = {
  id: 4880,
  numDossierNor: 'that whether wry',
  numeroDossierGAIA: 'but spiffy',
  identifiantGAIA: 14852,
  dateReceptionNor: dayjs('2026-01-19'),
  dateCreation: dayjs('2026-01-18'),
  dateTraitement: dayjs('2026-01-18'),
  validationDateNor: '03:02:00',
  codeOrga: 'curse',
  dosVerrou: 'beneath modulo',
  dateVerrou: dayjs('2026-01-19'),
  dosEnAttente: 'corner',
  attentePA: true,
  teRetroactif: false,
  cdAgent: 'what until',
  userCreation: 'ugly bourgeoisie',
  timeCreation: '13:41:00',
  userMaj: 'apud',
  timeMaj: '01:07:00',
  numMaj: 31912,
};

export const sampleWithNewData: NewDossier = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
