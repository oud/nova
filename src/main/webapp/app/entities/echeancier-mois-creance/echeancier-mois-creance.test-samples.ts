import { IEcheancierMoisCreance, NewEcheancierMoisCreance } from './echeancier-mois-creance.model';

export const sampleWithRequiredData: IEcheancierMoisCreance = {
  id: 21324,
};

export const sampleWithPartialData: IEcheancierMoisCreance = {
  id: 13417,
  userCreation: 'amid amongst excluding',
  timeCreation: '22:19:00',
};

export const sampleWithFullData: IEcheancierMoisCreance = {
  id: 28000,
  montantAttendu: 4069.2,
  userCreation: 'meanwhile',
  timeCreation: '16:58:00',
};

export const sampleWithNewData: NewEcheancierMoisCreance = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
