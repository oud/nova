import dayjs from 'dayjs/esm';

import { IInfosBancairesHisto, NewInfosBancairesHisto } from './infos-bancaires-histo.model';

export const sampleWithRequiredData: IInfosBancairesHisto = {
  id: 19194,
};

export const sampleWithPartialData: IInfosBancairesHisto = {
  id: 1825,
  titulaireCompteDebite: 'that nor',
  bic: 'OXWPSCZGXXX',
  iban: 'MC1047305694498009441973180',
  rumSepa: 'instead putrid',
  dtSignatureSepa: dayjs('2026-01-18'),
  timeCreation: '21:59:00',
};

export const sampleWithFullData: IInfosBancairesHisto = {
  id: 13428,
  titulaireCompteDebite: 'yum',
  bic: 'KQENFO63IBW',
  iban: 'ES2870590300560500906560',
  rumSepa: 'affectionate throughout understated',
  dtSignatureSepa: dayjs('2026-01-18'),
  userCreation: 'utilization transom yearly',
  timeCreation: '22:19:00',
};

export const sampleWithNewData: NewInfosBancairesHisto = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
