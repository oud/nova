import { IEtudeSolvabilite, NewEtudeSolvabilite } from './etude-solvabilite.model';

export const sampleWithRequiredData: IEtudeSolvabilite = {
  id: 8408,
};

export const sampleWithPartialData: IEtudeSolvabilite = {
  id: 16311,
};

export const sampleWithFullData: IEtudeSolvabilite = {
  id: 22155,
  userCreation: 'aw',
  timeCreation: '21:18:00',
};

export const sampleWithNewData: NewEtudeSolvabilite = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
