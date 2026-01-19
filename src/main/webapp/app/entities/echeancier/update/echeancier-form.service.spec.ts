import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../echeancier.test-samples';

import { EcheancierFormService } from './echeancier-form.service';

describe('Echeancier Form Service', () => {
  let service: EcheancierFormService;

  beforeEach(() => {
    service = TestBed.inject(EcheancierFormService);
  });

  describe('Service methods', () => {
    describe('createEcheancierFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createEcheancierFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            montantRAV: expect.any(Object),
            montantPenalite: expect.any(Object),
            montantRFG: expect.any(Object),
            codeMotif: expect.any(Object),
            typeRemboursement: expect.any(Object),
            codeMotifHorsDecret: expect.any(Object),
            premierVersement: expect.any(Object),
            detteSupBMAF: expect.any(Object),
            timeCreationEcheancier: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            penalite: expect.any(Object),
            etude: expect.any(Object),
            procedure: expect.any(Object),
          }),
        );
      });

      it('passing IEcheancier should create a new form with FormGroup', () => {
        const formGroup = service.createEcheancierFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            montantRAV: expect.any(Object),
            montantPenalite: expect.any(Object),
            montantRFG: expect.any(Object),
            codeMotif: expect.any(Object),
            typeRemboursement: expect.any(Object),
            codeMotifHorsDecret: expect.any(Object),
            premierVersement: expect.any(Object),
            detteSupBMAF: expect.any(Object),
            timeCreationEcheancier: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            penalite: expect.any(Object),
            etude: expect.any(Object),
            procedure: expect.any(Object),
          }),
        );
      });
    });

    describe('getEcheancier', () => {
      it('should return NewEcheancier for default Echeancier initial value', () => {
        const formGroup = service.createEcheancierFormGroup(sampleWithNewData);

        const echeancier = service.getEcheancier(formGroup);

        expect(echeancier).toMatchObject(sampleWithNewData);
      });

      it('should return NewEcheancier for empty Echeancier initial value', () => {
        const formGroup = service.createEcheancierFormGroup();

        const echeancier = service.getEcheancier(formGroup);

        expect(echeancier).toMatchObject({});
      });

      it('should return IEcheancier', () => {
        const formGroup = service.createEcheancierFormGroup(sampleWithRequiredData);

        const echeancier = service.getEcheancier(formGroup);

        expect(echeancier).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IEcheancier should not enable id FormControl', () => {
        const formGroup = service.createEcheancierFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewEcheancier should disable id FormControl', () => {
        const formGroup = service.createEcheancierFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
