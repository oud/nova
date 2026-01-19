import { IEtatDetteCreance, NewEtatDetteCreance } from './etat-dette-creance.model';

export const sampleWithRequiredData: IEtatDetteCreance = {
  id: 31760,
};

export const sampleWithPartialData: IEtatDetteCreance = {
  id: 68,
  timeCreation: '20:07:00',
};

export const sampleWithFullData: IEtatDetteCreance = {
  id: 31006,
  typeCreance: 'RTC',
  montantRecouvreInitial: 26164.11,
  userCreation: 'buzzing crossly',
  timeCreation: '06:40:00',
};

export const sampleWithNewData: NewEtatDetteCreance = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
