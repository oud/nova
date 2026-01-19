import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../infos-bancaires-histo.test-samples';

import { InfosBancairesHistoFormService } from './infos-bancaires-histo-form.service';

describe('InfosBancairesHisto Form Service', () => {
  let service: InfosBancairesHistoFormService;

  beforeEach(() => {
    service = TestBed.inject(InfosBancairesHistoFormService);
  });

  describe('Service methods', () => {
    describe('createInfosBancairesHistoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            titulaireCompteDebite: expect.any(Object),
            bic: expect.any(Object),
            iban: expect.any(Object),
            rumSepa: expect.any(Object),
            dtSignatureSepa: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            dossier: expect.any(Object),
            personne: expect.any(Object),
          }),
        );
      });

      it('passing IInfosBancairesHisto should create a new form with FormGroup', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            titulaireCompteDebite: expect.any(Object),
            bic: expect.any(Object),
            iban: expect.any(Object),
            rumSepa: expect.any(Object),
            dtSignatureSepa: expect.any(Object),
            userCreation: expect.any(Object),
            timeCreation: expect.any(Object),
            dossier: expect.any(Object),
            personne: expect.any(Object),
          }),
        );
      });
    });

    describe('getInfosBancairesHisto', () => {
      it('should return NewInfosBancairesHisto for default InfosBancairesHisto initial value', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup(sampleWithNewData);

        const infosBancairesHisto = service.getInfosBancairesHisto(formGroup);

        expect(infosBancairesHisto).toMatchObject(sampleWithNewData);
      });

      it('should return NewInfosBancairesHisto for empty InfosBancairesHisto initial value', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup();

        const infosBancairesHisto = service.getInfosBancairesHisto(formGroup);

        expect(infosBancairesHisto).toMatchObject({});
      });

      it('should return IInfosBancairesHisto', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup(sampleWithRequiredData);

        const infosBancairesHisto = service.getInfosBancairesHisto(formGroup);

        expect(infosBancairesHisto).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IInfosBancairesHisto should not enable id FormControl', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewInfosBancairesHisto should disable id FormControl', () => {
        const formGroup = service.createInfosBancairesHistoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
