import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../verification.test-samples';

import { VerificationFormService } from './verification-form.service';

describe('Verification Form Service', () => {
  let service: VerificationFormService;

  beforeEach(() => {
    service = TestBed.inject(VerificationFormService);
  });

  describe('Service methods', () => {
    describe('createVerificationFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createVerificationFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            motif: expect.any(Object),
            dateVerif: expect.any(Object),
            dateEligible: expect.any(Object),
            scoreVerif: expect.any(Object),
            codeAgentVerif: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
          }),
        );
      });

      it('passing IVerification should create a new form with FormGroup', () => {
        const formGroup = service.createVerificationFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            motif: expect.any(Object),
            dateVerif: expect.any(Object),
            dateEligible: expect.any(Object),
            scoreVerif: expect.any(Object),
            codeAgentVerif: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
          }),
        );
      });
    });

    describe('getVerification', () => {
      it('should return NewVerification for default Verification initial value', () => {
        const formGroup = service.createVerificationFormGroup(sampleWithNewData);

        const verification = service.getVerification(formGroup);

        expect(verification).toMatchObject(sampleWithNewData);
      });

      it('should return NewVerification for empty Verification initial value', () => {
        const formGroup = service.createVerificationFormGroup();

        const verification = service.getVerification(formGroup);

        expect(verification).toMatchObject({});
      });

      it('should return IVerification', () => {
        const formGroup = service.createVerificationFormGroup(sampleWithRequiredData);

        const verification = service.getVerification(formGroup);

        expect(verification).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IVerification should not enable id FormControl', () => {
        const formGroup = service.createVerificationFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewVerification should disable id FormControl', () => {
        const formGroup = service.createVerificationFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
