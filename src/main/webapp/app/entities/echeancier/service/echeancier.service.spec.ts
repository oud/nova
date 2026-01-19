import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IEcheancier } from '../echeancier.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../echeancier.test-samples';

import { EcheancierService } from './echeancier.service';

const requireRestSample: IEcheancier = {
  ...sampleWithRequiredData,
};

describe('Echeancier Service', () => {
  let service: EcheancierService;
  let httpMock: HttpTestingController;
  let expectedResult: IEcheancier | IEcheancier[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(EcheancierService);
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

    it('should create a Echeancier', () => {
      const echeancier = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(echeancier).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Echeancier', () => {
      const echeancier = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(echeancier).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Echeancier', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Echeancier', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Echeancier', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEcheancierToCollectionIfMissing', () => {
      it('should add a Echeancier to an empty array', () => {
        const echeancier: IEcheancier = sampleWithRequiredData;
        expectedResult = service.addEcheancierToCollectionIfMissing([], echeancier);
        expect(expectedResult).toEqual([echeancier]);
      });

      it('should not add a Echeancier to an array that contains it', () => {
        const echeancier: IEcheancier = sampleWithRequiredData;
        const echeancierCollection: IEcheancier[] = [
          {
            ...echeancier,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEcheancierToCollectionIfMissing(echeancierCollection, echeancier);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Echeancier to an array that doesn't contain it", () => {
        const echeancier: IEcheancier = sampleWithRequiredData;
        const echeancierCollection: IEcheancier[] = [sampleWithPartialData];
        expectedResult = service.addEcheancierToCollectionIfMissing(echeancierCollection, echeancier);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(echeancier);
      });

      it('should add only unique Echeancier to an array', () => {
        const echeancierArray: IEcheancier[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const echeancierCollection: IEcheancier[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierToCollectionIfMissing(echeancierCollection, ...echeancierArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const echeancier: IEcheancier = sampleWithRequiredData;
        const echeancier2: IEcheancier = sampleWithPartialData;
        expectedResult = service.addEcheancierToCollectionIfMissing([], echeancier, echeancier2);
        expect(expectedResult).toEqual([echeancier, echeancier2]);
      });

      it('should accept null and undefined values', () => {
        const echeancier: IEcheancier = sampleWithRequiredData;
        expectedResult = service.addEcheancierToCollectionIfMissing([], null, echeancier, undefined);
        expect(expectedResult).toEqual([echeancier]);
      });

      it('should return initial array if no Echeancier is added', () => {
        const echeancierCollection: IEcheancier[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierToCollectionIfMissing(echeancierCollection, undefined, null);
        expect(expectedResult).toEqual(echeancierCollection);
      });
    });

    describe('compareEcheancier', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEcheancier(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 15343 };
        const entity2 = null;

        const compareResult1 = service.compareEcheancier(entity1, entity2);
        const compareResult2 = service.compareEcheancier(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 15343 };
        const entity2 = { id: 2459 };

        const compareResult1 = service.compareEcheancier(entity1, entity2);
        const compareResult2 = service.compareEcheancier(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 15343 };
        const entity2 = { id: 15343 };

        const compareResult1 = service.compareEcheancier(entity1, entity2);
        const compareResult2 = service.compareEcheancier(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
