import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../echeancier-mois.test-samples';

import { EcheancierMoisFormService } from './echeancier-mois-form.service';

describe('EcheancierMois Form Service', () => {
  let service: EcheancierMoisFormService;

  beforeEach(() => {
    service = TestBed.inject(EcheancierMoisFormService);
  });

  describe('Service methods', () => {
    describe('createEcheancierMoisFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createEcheancierMoisFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            mois: expect.any(Object),
            creancesVisiblesRecouvrees: expect.any(Object),
            cdStatutActuel: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            echeancier: expect.any(Object),
          }),
        );
      });

      it('passing IEcheancierMois should create a new form with FormGroup', () => {
        const formGroup = service.createEcheancierMoisFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            mois: expect.any(Object),
            creancesVisiblesRecouvrees: expect.any(Object),
            cdStatutActuel: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            echeancier: expect.any(Object),
          }),
        );
      });
    });

    describe('getEcheancierMois', () => {
      it('should return NewEcheancierMois for default EcheancierMois initial value', () => {
        const formGroup = service.createEcheancierMoisFormGroup(sampleWithNewData);

        const echeancierMois = service.getEcheancierMois(formGroup);

        expect(echeancierMois).toMatchObject(sampleWithNewData);
      });

      it('should return NewEcheancierMois for empty EcheancierMois initial value', () => {
        const formGroup = service.createEcheancierMoisFormGroup();

        const echeancierMois = service.getEcheancierMois(formGroup);

        expect(echeancierMois).toMatchObject({});
      });

      it('should return IEcheancierMois', () => {
        const formGroup = service.createEcheancierMoisFormGroup(sampleWithRequiredData);

        const echeancierMois = service.getEcheancierMois(formGroup);

        expect(echeancierMois).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IEcheancierMois should not enable id FormControl', () => {
        const formGroup = service.createEcheancierMoisFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewEcheancierMois should disable id FormControl', () => {
        const formGroup = service.createEcheancierMoisFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
