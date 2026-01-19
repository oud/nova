import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IEcheancierMoisCreance } from '../echeancier-mois-creance.model';
import {
  sampleWithFullData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithRequiredData,
} from '../echeancier-mois-creance.test-samples';

import { EcheancierMoisCreanceService } from './echeancier-mois-creance.service';

const requireRestSample: IEcheancierMoisCreance = {
  ...sampleWithRequiredData,
};

describe('EcheancierMoisCreance Service', () => {
  let service: EcheancierMoisCreanceService;
  let httpMock: HttpTestingController;
  let expectedResult: IEcheancierMoisCreance | IEcheancierMoisCreance[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(EcheancierMoisCreanceService);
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

    it('should create a EcheancierMoisCreance', () => {
      const echeancierMoisCreance = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(echeancierMoisCreance).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a EcheancierMoisCreance', () => {
      const echeancierMoisCreance = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(echeancierMoisCreance).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a EcheancierMoisCreance', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of EcheancierMoisCreance', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a EcheancierMoisCreance', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEcheancierMoisCreanceToCollectionIfMissing', () => {
      it('should add a EcheancierMoisCreance to an empty array', () => {
        const echeancierMoisCreance: IEcheancierMoisCreance = sampleWithRequiredData;
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing([], echeancierMoisCreance);
        expect(expectedResult).toEqual([echeancierMoisCreance]);
      });

      it('should not add a EcheancierMoisCreance to an array that contains it', () => {
        const echeancierMoisCreance: IEcheancierMoisCreance = sampleWithRequiredData;
        const echeancierMoisCreanceCollection: IEcheancierMoisCreance[] = [
          {
            ...echeancierMoisCreance,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing(echeancierMoisCreanceCollection, echeancierMoisCreance);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a EcheancierMoisCreance to an array that doesn't contain it", () => {
        const echeancierMoisCreance: IEcheancierMoisCreance = sampleWithRequiredData;
        const echeancierMoisCreanceCollection: IEcheancierMoisCreance[] = [sampleWithPartialData];
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing(echeancierMoisCreanceCollection, echeancierMoisCreance);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(echeancierMoisCreance);
      });

      it('should add only unique EcheancierMoisCreance to an array', () => {
        const echeancierMoisCreanceArray: IEcheancierMoisCreance[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const echeancierMoisCreanceCollection: IEcheancierMoisCreance[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing(
          echeancierMoisCreanceCollection,
          ...echeancierMoisCreanceArray,
        );
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const echeancierMoisCreance: IEcheancierMoisCreance = sampleWithRequiredData;
        const echeancierMoisCreance2: IEcheancierMoisCreance = sampleWithPartialData;
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing([], echeancierMoisCreance, echeancierMoisCreance2);
        expect(expectedResult).toEqual([echeancierMoisCreance, echeancierMoisCreance2]);
      });

      it('should accept null and undefined values', () => {
        const echeancierMoisCreance: IEcheancierMoisCreance = sampleWithRequiredData;
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing([], null, echeancierMoisCreance, undefined);
        expect(expectedResult).toEqual([echeancierMoisCreance]);
      });

      it('should return initial array if no EcheancierMoisCreance is added', () => {
        const echeancierMoisCreanceCollection: IEcheancierMoisCreance[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierMoisCreanceToCollectionIfMissing(echeancierMoisCreanceCollection, undefined, null);
        expect(expectedResult).toEqual(echeancierMoisCreanceCollection);
      });
    });

    describe('compareEcheancierMoisCreance', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEcheancierMoisCreance(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 5082 };
        const entity2 = null;

        const compareResult1 = service.compareEcheancierMoisCreance(entity1, entity2);
        const compareResult2 = service.compareEcheancierMoisCreance(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 5082 };
        const entity2 = { id: 27406 };

        const compareResult1 = service.compareEcheancierMoisCreance(entity1, entity2);
        const compareResult2 = service.compareEcheancierMoisCreance(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 5082 };
        const entity2 = { id: 5082 };

        const compareResult1 = service.compareEcheancierMoisCreance(entity1, entity2);
        const compareResult2 = service.compareEcheancierMoisCreance(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
