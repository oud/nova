import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../mois-solvabilite.test-samples';

import { MoisSolvabiliteFormService } from './mois-solvabilite-form.service';

describe('MoisSolvabilite Form Service', () => {
  let service: MoisSolvabiliteFormService;

  beforeEach(() => {
    service = TestBed.inject(MoisSolvabiliteFormService);
  });

  describe('Service methods', () => {
    describe('createMoisSolvabiliteFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            mois: expect.any(Object),
            codeEtat: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            etudeSolvabilite: expect.any(Object),
          }),
        );
      });

      it('passing IMoisSolvabilite should create a new form with FormGroup', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            mois: expect.any(Object),
            codeEtat: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            etudeSolvabilite: expect.any(Object),
          }),
        );
      });
    });

    describe('getMoisSolvabilite', () => {
      it('should return NewMoisSolvabilite for default MoisSolvabilite initial value', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup(sampleWithNewData);

        const moisSolvabilite = service.getMoisSolvabilite(formGroup);

        expect(moisSolvabilite).toMatchObject(sampleWithNewData);
      });

      it('should return NewMoisSolvabilite for empty MoisSolvabilite initial value', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup();

        const moisSolvabilite = service.getMoisSolvabilite(formGroup);

        expect(moisSolvabilite).toMatchObject({});
      });

      it('should return IMoisSolvabilite', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup(sampleWithRequiredData);

        const moisSolvabilite = service.getMoisSolvabilite(formGroup);

        expect(moisSolvabilite).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IMoisSolvabilite should not enable id FormControl', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewMoisSolvabilite should disable id FormControl', () => {
        const formGroup = service.createMoisSolvabiliteFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
