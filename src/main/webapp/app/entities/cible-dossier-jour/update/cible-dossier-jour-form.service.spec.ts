import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../cible-dossier-jour.test-samples';

import { CibleDossierJourFormService } from './cible-dossier-jour-form.service';

describe('CibleDossierJour Form Service', () => {
  let service: CibleDossierJourFormService;

  beforeEach(() => {
    service = TestBed.inject(CibleDossierJourFormService);
  });

  describe('Service methods', () => {
    describe('createCibleDossierJourFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCibleDossierJourFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            code: expect.any(Object),
            userMaj: expect.any(Object),
            majDate: expect.any(Object),
            numMaj: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });

      it('passing ICibleDossierJour should create a new form with FormGroup', () => {
        const formGroup = service.createCibleDossierJourFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            code: expect.any(Object),
            userMaj: expect.any(Object),
            majDate: expect.any(Object),
            numMaj: expect.any(Object),
            dossier: expect.any(Object),
          }),
        );
      });
    });

    describe('getCibleDossierJour', () => {
      it('should return NewCibleDossierJour for default CibleDossierJour initial value', () => {
        const formGroup = service.createCibleDossierJourFormGroup(sampleWithNewData);

        const cibleDossierJour = service.getCibleDossierJour(formGroup);

        expect(cibleDossierJour).toMatchObject(sampleWithNewData);
      });

      it('should return NewCibleDossierJour for empty CibleDossierJour initial value', () => {
        const formGroup = service.createCibleDossierJourFormGroup();

        const cibleDossierJour = service.getCibleDossierJour(formGroup);

        expect(cibleDossierJour).toMatchObject({});
      });

      it('should return ICibleDossierJour', () => {
        const formGroup = service.createCibleDossierJourFormGroup(sampleWithRequiredData);

        const cibleDossierJour = service.getCibleDossierJour(formGroup);

        expect(cibleDossierJour).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICibleDossierJour should not enable id FormControl', () => {
        const formGroup = service.createCibleDossierJourFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCibleDossierJour should disable id FormControl', () => {
        const formGroup = service.createCibleDossierJourFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
