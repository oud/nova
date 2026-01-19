import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IEcheancierMois } from '../echeancier-mois.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../echeancier-mois.test-samples';

import { EcheancierMoisService, RestEcheancierMois } from './echeancier-mois.service';

const requireRestSample: RestEcheancierMois = {
  ...sampleWithRequiredData,
  mois: sampleWithRequiredData.mois?.format(DATE_FORMAT),
};

describe('EcheancierMois Service', () => {
  let service: EcheancierMoisService;
  let httpMock: HttpTestingController;
  let expectedResult: IEcheancierMois | IEcheancierMois[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(EcheancierMoisService);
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

    it('should create a EcheancierMois', () => {
      const echeancierMois = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(echeancierMois).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a EcheancierMois', () => {
      const echeancierMois = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(echeancierMois).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a EcheancierMois', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of EcheancierMois', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a EcheancierMois', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEcheancierMoisToCollectionIfMissing', () => {
      it('should add a EcheancierMois to an empty array', () => {
        const echeancierMois: IEcheancierMois = sampleWithRequiredData;
        expectedResult = service.addEcheancierMoisToCollectionIfMissing([], echeancierMois);
        expect(expectedResult).toEqual([echeancierMois]);
      });

      it('should not add a EcheancierMois to an array that contains it', () => {
        const echeancierMois: IEcheancierMois = sampleWithRequiredData;
        const echeancierMoisCollection: IEcheancierMois[] = [
          {
            ...echeancierMois,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEcheancierMoisToCollectionIfMissing(echeancierMoisCollection, echeancierMois);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a EcheancierMois to an array that doesn't contain it", () => {
        const echeancierMois: IEcheancierMois = sampleWithRequiredData;
        const echeancierMoisCollection: IEcheancierMois[] = [sampleWithPartialData];
        expectedResult = service.addEcheancierMoisToCollectionIfMissing(echeancierMoisCollection, echeancierMois);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(echeancierMois);
      });

      it('should add only unique EcheancierMois to an array', () => {
        const echeancierMoisArray: IEcheancierMois[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const echeancierMoisCollection: IEcheancierMois[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierMoisToCollectionIfMissing(echeancierMoisCollection, ...echeancierMoisArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const echeancierMois: IEcheancierMois = sampleWithRequiredData;
        const echeancierMois2: IEcheancierMois = sampleWithPartialData;
        expectedResult = service.addEcheancierMoisToCollectionIfMissing([], echeancierMois, echeancierMois2);
        expect(expectedResult).toEqual([echeancierMois, echeancierMois2]);
      });

      it('should accept null and undefined values', () => {
        const echeancierMois: IEcheancierMois = sampleWithRequiredData;
        expectedResult = service.addEcheancierMoisToCollectionIfMissing([], null, echeancierMois, undefined);
        expect(expectedResult).toEqual([echeancierMois]);
      });

      it('should return initial array if no EcheancierMois is added', () => {
        const echeancierMoisCollection: IEcheancierMois[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierMoisToCollectionIfMissing(echeancierMoisCollection, undefined, null);
        expect(expectedResult).toEqual(echeancierMoisCollection);
      });
    });

    describe('compareEcheancierMois', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEcheancierMois(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 19935 };
        const entity2 = null;

        const compareResult1 = service.compareEcheancierMois(entity1, entity2);
        const compareResult2 = service.compareEcheancierMois(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 19935 };
        const entity2 = { id: 8138 };

        const compareResult1 = service.compareEcheancierMois(entity1, entity2);
        const compareResult2 = service.compareEcheancierMois(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 19935 };
        const entity2 = { id: 19935 };

        const compareResult1 = service.compareEcheancierMois(entity1, entity2);
        const compareResult2 = service.compareEcheancierMois(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
