import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../situation-pro.test-samples';

import { SituationProFormService } from './situation-pro-form.service';

describe('SituationPro Form Service', () => {
  let service: SituationProFormService;

  beforeEach(() => {
    service = TestBed.inject(SituationProFormService);
  });

  describe('Service methods', () => {
    describe('createSituationProFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createSituationProFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dateDebut: expect.any(Object),
            dateFin: expect.any(Object),
            code: expect.any(Object),
            commentaire: expect.any(Object),
            idDebiteur: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            debiteur: expect.any(Object),
          }),
        );
      });

      it('passing ISituationPro should create a new form with FormGroup', () => {
        const formGroup = service.createSituationProFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            dateDebut: expect.any(Object),
            dateFin: expect.any(Object),
            code: expect.any(Object),
            commentaire: expect.any(Object),
            idDebiteur: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            debiteur: expect.any(Object),
          }),
        );
      });
    });

    describe('getSituationPro', () => {
      it('should return NewSituationPro for default SituationPro initial value', () => {
        const formGroup = service.createSituationProFormGroup(sampleWithNewData);

        const situationPro = service.getSituationPro(formGroup);

        expect(situationPro).toMatchObject(sampleWithNewData);
      });

      it('should return NewSituationPro for empty SituationPro initial value', () => {
        const formGroup = service.createSituationProFormGroup();

        const situationPro = service.getSituationPro(formGroup);

        expect(situationPro).toMatchObject({});
      });

      it('should return ISituationPro', () => {
        const formGroup = service.createSituationProFormGroup(sampleWithRequiredData);

        const situationPro = service.getSituationPro(formGroup);

        expect(situationPro).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ISituationPro should not enable id FormControl', () => {
        const formGroup = service.createSituationProFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewSituationPro should disable id FormControl', () => {
        const formGroup = service.createSituationProFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
