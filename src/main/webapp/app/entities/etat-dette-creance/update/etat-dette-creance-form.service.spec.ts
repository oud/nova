import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../etat-dette-creance.test-samples';

import { EtatDetteCreanceFormService } from './etat-dette-creance-form.service';

describe('EtatDetteCreance Form Service', () => {
  let service: EtatDetteCreanceFormService;

  beforeEach(() => {
    service = TestBed.inject(EtatDetteCreanceFormService);
  });

  describe('Service methods', () => {
    describe('createEtatDetteCreanceFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            typeCreance: expect.any(Object),
            montantRecouvreInitial: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            echeancier: expect.any(Object),
          }),
        );
      });

      it('passing IEtatDetteCreance should create a new form with FormGroup', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            typeCreance: expect.any(Object),
            montantRecouvreInitial: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            echeancier: expect.any(Object),
          }),
        );
      });
    });

    describe('getEtatDetteCreance', () => {
      it('should return NewEtatDetteCreance for default EtatDetteCreance initial value', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup(sampleWithNewData);

        const etatDetteCreance = service.getEtatDetteCreance(formGroup);

        expect(etatDetteCreance).toMatchObject(sampleWithNewData);
      });

      it('should return NewEtatDetteCreance for empty EtatDetteCreance initial value', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup();

        const etatDetteCreance = service.getEtatDetteCreance(formGroup);

        expect(etatDetteCreance).toMatchObject({});
      });

      it('should return IEtatDetteCreance', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup(sampleWithRequiredData);

        const etatDetteCreance = service.getEtatDetteCreance(formGroup);

        expect(etatDetteCreance).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IEtatDetteCreance should not enable id FormControl', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewEtatDetteCreance should disable id FormControl', () => {
        const formGroup = service.createEtatDetteCreanceFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
