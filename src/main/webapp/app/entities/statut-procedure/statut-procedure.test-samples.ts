import dayjs from 'dayjs/esm';

import { IStatutProcedure, NewStatutProcedure } from './statut-procedure.model';

export const sampleWithRequiredData: IStatutProcedure = {
  id: 23965,
};

export const sampleWithPartialData: IStatutProcedure = {
  id: 627,
  motif: 'DETTE_SOLDEE',
  dateDebut: dayjs('2026-01-18'),
  dateFin: dayjs('2026-01-18'),
  commentaire: 'knavishly a',
  motifDetailCloPro: 'er secret alongside',
  flagIfEnCours: true,
  userCreation: 'antique regal',
  userMaj: 'or off',
};

export const sampleWithFullData: IStatutProcedure = {
  id: 12251,
  statut: 'A_INITIALISER',
  motif: 'DECES',
  dateDebut: dayjs('2026-01-18'),
  dateFin: dayjs('2026-01-18'),
  commentaire: 'barring quantify eek',
  motifDetailCloPro: 'plus um',
  flagIfEnCours: true,
  flagEnvoiCourrier: true,
  cdAgent: 'aha',
  userCreation: 'out shocked',
  timeCreation: '19:17:00',
  userMaj: 'coagulate whether',
  timeMaj: '03:34:00',
  numMaj: 1001,
};

export const sampleWithNewData: NewStatutProcedure = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
