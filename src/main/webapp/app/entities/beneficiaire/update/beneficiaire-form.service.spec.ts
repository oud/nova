import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../beneficiaire.test-samples';

import { BeneficiaireFormService } from './beneficiaire-form.service';

describe('Beneficiaire Form Service', () => {
  let service: BeneficiaireFormService;

  beforeEach(() => {
    service = TestBed.inject(BeneficiaireFormService);
  });

  describe('Service methods', () => {
    describe('createBeneficiaireFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createBeneficiaireFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            montantBasePA: expect.any(Object),
            dateSortie: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            titreExecutoire: expect.any(Object),
            personne: expect.any(Object),
          }),
        );
      });

      it('passing IBeneficiaire should create a new form with FormGroup', () => {
        const formGroup = service.createBeneficiaireFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            montantBasePA: expect.any(Object),
            dateSortie: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            titreExecutoire: expect.any(Object),
            personne: expect.any(Object),
          }),
        );
      });
    });

    describe('getBeneficiaire', () => {
      it('should return NewBeneficiaire for default Beneficiaire initial value', () => {
        const formGroup = service.createBeneficiaireFormGroup(sampleWithNewData);

        const beneficiaire = service.getBeneficiaire(formGroup);

        expect(beneficiaire).toMatchObject(sampleWithNewData);
      });

      it('should return NewBeneficiaire for empty Beneficiaire initial value', () => {
        const formGroup = service.createBeneficiaireFormGroup();

        const beneficiaire = service.getBeneficiaire(formGroup);

        expect(beneficiaire).toMatchObject({});
      });

      it('should return IBeneficiaire', () => {
        const formGroup = service.createBeneficiaireFormGroup(sampleWithRequiredData);

        const beneficiaire = service.getBeneficiaire(formGroup);

        expect(beneficiaire).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IBeneficiaire should not enable id FormControl', () => {
        const formGroup = service.createBeneficiaireFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewBeneficiaire should disable id FormControl', () => {
        const formGroup = service.createBeneficiaireFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
