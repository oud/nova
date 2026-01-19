import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../statut-procedure.test-samples';

import { StatutProcedureFormService } from './statut-procedure-form.service';

describe('StatutProcedure Form Service', () => {
  let service: StatutProcedureFormService;

  beforeEach(() => {
    service = TestBed.inject(StatutProcedureFormService);
  });

  describe('Service methods', () => {
    describe('createStatutProcedureFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createStatutProcedureFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            statut: expect.any(Object),
            motif: expect.any(Object),
            dateDebut: expect.any(Object),
            dateFin: expect.any(Object),
            commentaire: expect.any(Object),
            motifDetailCloPro: expect.any(Object),
            flagIfEnCours: expect.any(Object),
            flagEnvoiCourrier: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            procedure: expect.any(Object),
          }),
        );
      });

      it('passing IStatutProcedure should create a new form with FormGroup', () => {
        const formGroup = service.createStatutProcedureFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            statut: expect.any(Object),
            motif: expect.any(Object),
            dateDebut: expect.any(Object),
            dateFin: expect.any(Object),
            commentaire: expect.any(Object),
            motifDetailCloPro: expect.any(Object),
            flagIfEnCours: expect.any(Object),
            flagEnvoiCourrier: expect.any(Object),
            cdAgent: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
            procedure: expect.any(Object),
          }),
        );
      });
    });

    describe('getStatutProcedure', () => {
      it('should return NewStatutProcedure for default StatutProcedure initial value', () => {
        const formGroup = service.createStatutProcedureFormGroup(sampleWithNewData);

        const statutProcedure = service.getStatutProcedure(formGroup);

        expect(statutProcedure).toMatchObject(sampleWithNewData);
      });

      it('should return NewStatutProcedure for empty StatutProcedure initial value', () => {
        const formGroup = service.createStatutProcedureFormGroup();

        const statutProcedure = service.getStatutProcedure(formGroup);

        expect(statutProcedure).toMatchObject({});
      });

      it('should return IStatutProcedure', () => {
        const formGroup = service.createStatutProcedureFormGroup(sampleWithRequiredData);

        const statutProcedure = service.getStatutProcedure(formGroup);

        expect(statutProcedure).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IStatutProcedure should not enable id FormControl', () => {
        const formGroup = service.createStatutProcedureFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewStatutProcedure should disable id FormControl', () => {
        const formGroup = service.createStatutProcedureFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
