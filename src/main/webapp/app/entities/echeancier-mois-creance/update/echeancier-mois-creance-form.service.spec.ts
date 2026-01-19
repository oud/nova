import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../echeancier-mois-creance.test-samples';

import { EcheancierMoisCreanceFormService } from './echeancier-mois-creance-form.service';

describe('EcheancierMoisCreance Form Service', () => {
  let service: EcheancierMoisCreanceFormService;

  beforeEach(() => {
    service = TestBed.inject(EcheancierMoisCreanceFormService);
  });

  describe('Service methods', () => {
    describe('createEcheancierMoisCreanceFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            montantAttendu: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            echeancierMois: expect.any(Object),
          }),
        );
      });

      it('passing IEcheancierMoisCreance should create a new form with FormGroup', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            montantAttendu: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            echeancierMois: expect.any(Object),
          }),
        );
      });
    });

    describe('getEcheancierMoisCreance', () => {
      it('should return NewEcheancierMoisCreance for default EcheancierMoisCreance initial value', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup(sampleWithNewData);

        const echeancierMoisCreance = service.getEcheancierMoisCreance(formGroup);

        expect(echeancierMoisCreance).toMatchObject(sampleWithNewData);
      });

      it('should return NewEcheancierMoisCreance for empty EcheancierMoisCreance initial value', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup();

        const echeancierMoisCreance = service.getEcheancierMoisCreance(formGroup);

        expect(echeancierMoisCreance).toMatchObject({});
      });

      it('should return IEcheancierMoisCreance', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup(sampleWithRequiredData);

        const echeancierMoisCreance = service.getEcheancierMoisCreance(formGroup);

        expect(echeancierMoisCreance).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IEcheancierMoisCreance should not enable id FormControl', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewEcheancierMoisCreance should disable id FormControl', () => {
        const formGroup = service.createEcheancierMoisCreanceFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
