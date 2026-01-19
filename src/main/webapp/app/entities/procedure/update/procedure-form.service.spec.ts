import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../procedure.test-samples';

import { ProcedureFormService } from './procedure-form.service';

describe('Procedure Form Service', () => {
  let service: ProcedureFormService;

  beforeEach(() => {
    service = TestBed.inject(ProcedureFormService);
  });

  describe('Service methods', () => {
    describe('createProcedureFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createProcedureFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            rang: expect.any(Object),
            nature: expect.any(Object),
            dateInit: expect.any(Object),
            dateSusp: expect.any(Object),
            dateCloture: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });

      it('passing IProcedure should create a new form with FormGroup', () => {
        const formGroup = service.createProcedureFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            rang: expect.any(Object),
            nature: expect.any(Object),
            dateInit: expect.any(Object),
            dateSusp: expect.any(Object),
            dateCloture: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });
    });

    describe('getProcedure', () => {
      it('should return NewProcedure for default Procedure initial value', () => {
        const formGroup = service.createProcedureFormGroup(sampleWithNewData);

        const procedure = service.getProcedure(formGroup);

        expect(procedure).toMatchObject(sampleWithNewData);
      });

      it('should return NewProcedure for empty Procedure initial value', () => {
        const formGroup = service.createProcedureFormGroup();

        const procedure = service.getProcedure(formGroup);

        expect(procedure).toMatchObject({});
      });

      it('should return IProcedure', () => {
        const formGroup = service.createProcedureFormGroup(sampleWithRequiredData);

        const procedure = service.getProcedure(formGroup);

        expect(procedure).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IProcedure should not enable id FormControl', () => {
        const formGroup = service.createProcedureFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewProcedure should disable id FormControl', () => {
        const formGroup = service.createProcedureFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
