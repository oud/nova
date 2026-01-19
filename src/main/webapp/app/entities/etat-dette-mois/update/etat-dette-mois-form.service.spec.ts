import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../etat-dette-mois.test-samples';

import { EtatDetteMoisFormService } from './etat-dette-mois-form.service';

describe('EtatDetteMois Form Service', () => {
  let service: EtatDetteMoisFormService;

  beforeEach(() => {
    service = TestBed.inject(EtatDetteMoisFormService);
  });

  describe('Service methods', () => {
    describe('createEtatDetteMoisFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createEtatDetteMoisFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            mois: expect.any(Object),
            montantPADu: expect.any(Object),
            montantPAVerse: expect.any(Object),
            montantASFR: expect.any(Object),
            asfrSaisie: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            echeancier: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });

      it('passing IEtatDetteMois should create a new form with FormGroup', () => {
        const formGroup = service.createEtatDetteMoisFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            mois: expect.any(Object),
            montantPADu: expect.any(Object),
            montantPAVerse: expect.any(Object),
            montantASFR: expect.any(Object),
            asfrSaisie: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            echeancier: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });
    });

    describe('getEtatDetteMois', () => {
      it('should return NewEtatDetteMois for default EtatDetteMois initial value', () => {
        const formGroup = service.createEtatDetteMoisFormGroup(sampleWithNewData);

        const etatDetteMois = service.getEtatDetteMois(formGroup);

        expect(etatDetteMois).toMatchObject(sampleWithNewData);
      });

      it('should return NewEtatDetteMois for empty EtatDetteMois initial value', () => {
        const formGroup = service.createEtatDetteMoisFormGroup();

        const etatDetteMois = service.getEtatDetteMois(formGroup);

        expect(etatDetteMois).toMatchObject({});
      });

      it('should return IEtatDetteMois', () => {
        const formGroup = service.createEtatDetteMoisFormGroup(sampleWithRequiredData);

        const etatDetteMois = service.getEtatDetteMois(formGroup);

        expect(etatDetteMois).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IEtatDetteMois should not enable id FormControl', () => {
        const formGroup = service.createEtatDetteMoisFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewEtatDetteMois should disable id FormControl', () => {
        const formGroup = service.createEtatDetteMoisFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
