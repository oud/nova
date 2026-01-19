import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../personne.test-samples';

import { PersonneFormService } from './personne-form.service';

describe('Personne Form Service', () => {
  let service: PersonneFormService;

  beforeEach(() => {
    service = TestBed.inject(PersonneFormService);
  });

  describe('Service methods', () => {
    describe('createPersonneFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createPersonneFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nir: expect.any(Object),
            cleNir: expect.any(Object),
            numAllocCristal: expect.any(Object),
            numPersCristal: expect.any(Object),
            cdOrganisme: expect.any(Object),
            typeOrganisme: expect.any(Object),
            numInterneTiers: expect.any(Object),
            numTiers: expect.any(Object),
            rangFonctionTiers: expect.any(Object),
            dtdSitfam: expect.any(Object),
            cdSitfam: expect.any(Object),
            cdNationalite: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
          }),
        );
      });

      it('passing IPersonne should create a new form with FormGroup', () => {
        const formGroup = service.createPersonneFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nir: expect.any(Object),
            cleNir: expect.any(Object),
            numAllocCristal: expect.any(Object),
            numPersCristal: expect.any(Object),
            cdOrganisme: expect.any(Object),
            typeOrganisme: expect.any(Object),
            numInterneTiers: expect.any(Object),
            numTiers: expect.any(Object),
            rangFonctionTiers: expect.any(Object),
            dtdSitfam: expect.any(Object),
            cdSitfam: expect.any(Object),
            cdNationalite: expect.any(Object),
            userMaj: expect.any(Object),
            timeMaj: expect.any(Object),
            numMaj: expect.any(Object),
          }),
        );
      });
    });

    describe('getPersonne', () => {
      it('should return NewPersonne for default Personne initial value', () => {
        const formGroup = service.createPersonneFormGroup(sampleWithNewData);

        const personne = service.getPersonne(formGroup);

        expect(personne).toMatchObject(sampleWithNewData);
      });

      it('should return NewPersonne for empty Personne initial value', () => {
        const formGroup = service.createPersonneFormGroup();

        const personne = service.getPersonne(formGroup);

        expect(personne).toMatchObject({});
      });

      it('should return IPersonne', () => {
        const formGroup = service.createPersonneFormGroup(sampleWithRequiredData);

        const personne = service.getPersonne(formGroup);

        expect(personne).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IPersonne should not enable id FormControl', () => {
        const formGroup = service.createPersonneFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewPersonne should disable id FormControl', () => {
        const formGroup = service.createPersonneFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
