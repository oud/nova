import { IEcheancierMoisStatutHisto, NewEcheancierMoisStatutHisto } from './echeancier-mois-statut-histo.model';

export const sampleWithRequiredData: IEcheancierMoisStatutHisto = {
  id: 12394,
};

export const sampleWithPartialData: IEcheancierMoisStatutHisto = {
  id: 320,
  userCreation: 'beneath',
};

export const sampleWithFullData: IEcheancierMoisStatutHisto = {
  id: 3710,
  cdStatut: 'ACTIF',
  userCreation: 'sheepishly whose assured',
};

export const sampleWithNewData: NewEcheancierMoisStatutHisto = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
