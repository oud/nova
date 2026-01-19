import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../titre-executoire.test-samples';

import { TitreExecutoireFormService } from './titre-executoire-form.service';

describe('TitreExecutoire Form Service', () => {
  let service: TitreExecutoireFormService;

  beforeEach(() => {
    service = TestBed.inject(TitreExecutoireFormService);
  });

  describe('Service methods', () => {
    describe('createTitreExecutoireFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTitreExecutoireFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });

      it('passing ITitreExecutoire should create a new form with FormGroup', () => {
        const formGroup = service.createTitreExecutoireFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });
    });

    describe('getTitreExecutoire', () => {
      it('should return NewTitreExecutoire for default TitreExecutoire initial value', () => {
        const formGroup = service.createTitreExecutoireFormGroup(sampleWithNewData);

        const titreExecutoire = service.getTitreExecutoire(formGroup);

        expect(titreExecutoire).toMatchObject(sampleWithNewData);
      });

      it('should return NewTitreExecutoire for empty TitreExecutoire initial value', () => {
        const formGroup = service.createTitreExecutoireFormGroup();

        const titreExecutoire = service.getTitreExecutoire(formGroup);

        expect(titreExecutoire).toMatchObject({});
      });

      it('should return ITitreExecutoire', () => {
        const formGroup = service.createTitreExecutoireFormGroup(sampleWithRequiredData);

        const titreExecutoire = service.getTitreExecutoire(formGroup);

        expect(titreExecutoire).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITitreExecutoire should not enable id FormControl', () => {
        const formGroup = service.createTitreExecutoireFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTitreExecutoire should disable id FormControl', () => {
        const formGroup = service.createTitreExecutoireFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
