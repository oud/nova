import { IHistoriqueAction, NewHistoriqueAction } from './historique-action.model';

export const sampleWithRequiredData: IHistoriqueAction = {
  id: 829,
};

export const sampleWithPartialData: IHistoriqueAction = {
  id: 25980,
  codeOrga: 'huff beside',
  libelle: 'off hmph absent',
  detail: 'yuck ha',
  valeurAv: 'daintily elementary loyally',
  valeurAp: 'spice redress naturally',
  userCreation: 'unnaturally but',
  timeCreation: '07:57:00',
};

export const sampleWithFullData: IHistoriqueAction = {
  id: 1268,
  codeOrga: 'inconsequential',
  libelle: 'unimportant',
  detail: 'pish outrun intellect',
  valeurAv: 'onto',
  valeurAp: 'drat',
  date: '20:46:00',
  origine: 'IF',
  cdAgent: 'as',
  userCreation: 'inwardly keel',
  timeCreation: '14:21:00',
  userMaj: 'wherever speedy',
  timeMaj: '02:17:00',
  numMaj: 17646,
};

export const sampleWithNewData: NewHistoriqueAction = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
