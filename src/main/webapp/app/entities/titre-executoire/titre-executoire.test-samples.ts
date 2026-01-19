import { ITitreExecutoire, NewTitreExecutoire } from './titre-executoire.model';

export const sampleWithRequiredData: ITitreExecutoire = {
  id: 15152,
};

export const sampleWithPartialData: ITitreExecutoire = {
  id: 26831,
  userMaj: 'overcooked',
  timeMaj: '11:21:00',
  numMaj: 24934,
};

export const sampleWithFullData: ITitreExecutoire = {
  id: 14079,
  userMaj: 'oof convection pearl',
  timeMaj: '17:01:00',
  numMaj: 11716,
};

export const sampleWithNewData: NewTitreExecutoire = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
