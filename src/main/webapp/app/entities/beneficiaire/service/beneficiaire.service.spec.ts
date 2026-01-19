import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IBeneficiaire } from '../beneficiaire.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../beneficiaire.test-samples';

import { BeneficiaireService, RestBeneficiaire } from './beneficiaire.service';

const requireRestSample: RestBeneficiaire = {
  ...sampleWithRequiredData,
  dateSortie: sampleWithRequiredData.dateSortie?.format(DATE_FORMAT),
};

describe('Beneficiaire Service', () => {
  let service: BeneficiaireService;
  let httpMock: HttpTestingController;
  let expectedResult: IBeneficiaire | IBeneficiaire[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(BeneficiaireService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a Beneficiaire', () => {
      const beneficiaire = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(beneficiaire).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Beneficiaire', () => {
      const beneficiaire = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(beneficiaire).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Beneficiaire', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Beneficiaire', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Beneficiaire', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addBeneficiaireToCollectionIfMissing', () => {
      it('should add a Beneficiaire to an empty array', () => {
        const beneficiaire: IBeneficiaire = sampleWithRequiredData;
        expectedResult = service.addBeneficiaireToCollectionIfMissing([], beneficiaire);
        expect(expectedResult).toEqual([beneficiaire]);
      });

      it('should not add a Beneficiaire to an array that contains it', () => {
        const beneficiaire: IBeneficiaire = sampleWithRequiredData;
        const beneficiaireCollection: IBeneficiaire[] = [
          {
            ...beneficiaire,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addBeneficiaireToCollectionIfMissing(beneficiaireCollection, beneficiaire);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Beneficiaire to an array that doesn't contain it", () => {
        const beneficiaire: IBeneficiaire = sampleWithRequiredData;
        const beneficiaireCollection: IBeneficiaire[] = [sampleWithPartialData];
        expectedResult = service.addBeneficiaireToCollectionIfMissing(beneficiaireCollection, beneficiaire);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(beneficiaire);
      });

      it('should add only unique Beneficiaire to an array', () => {
        const beneficiaireArray: IBeneficiaire[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const beneficiaireCollection: IBeneficiaire[] = [sampleWithRequiredData];
        expectedResult = service.addBeneficiaireToCollectionIfMissing(beneficiaireCollection, ...beneficiaireArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const beneficiaire: IBeneficiaire = sampleWithRequiredData;
        const beneficiaire2: IBeneficiaire = sampleWithPartialData;
        expectedResult = service.addBeneficiaireToCollectionIfMissing([], beneficiaire, beneficiaire2);
        expect(expectedResult).toEqual([beneficiaire, beneficiaire2]);
      });

      it('should accept null and undefined values', () => {
        const beneficiaire: IBeneficiaire = sampleWithRequiredData;
        expectedResult = service.addBeneficiaireToCollectionIfMissing([], null, beneficiaire, undefined);
        expect(expectedResult).toEqual([beneficiaire]);
      });

      it('should return initial array if no Beneficiaire is added', () => {
        const beneficiaireCollection: IBeneficiaire[] = [sampleWithRequiredData];
        expectedResult = service.addBeneficiaireToCollectionIfMissing(beneficiaireCollection, undefined, null);
        expect(expectedResult).toEqual(beneficiaireCollection);
      });
    });

    describe('compareBeneficiaire', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareBeneficiaire(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 16959 };
        const entity2 = null;

        const compareResult1 = service.compareBeneficiaire(entity1, entity2);
        const compareResult2 = service.compareBeneficiaire(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 16959 };
        const entity2 = { id: 901 };

        const compareResult1 = service.compareBeneficiaire(entity1, entity2);
        const compareResult2 = service.compareBeneficiaire(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 16959 };
        const entity2 = { id: 16959 };

        const compareResult1 = service.compareBeneficiaire(entity1, entity2);
        const compareResult2 = service.compareBeneficiaire(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
