import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IEtatDetteMois } from '../etat-dette-mois.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../etat-dette-mois.test-samples';

import { EtatDetteMoisService, RestEtatDetteMois } from './etat-dette-mois.service';

const requireRestSample: RestEtatDetteMois = {
  ...sampleWithRequiredData,
  mois: sampleWithRequiredData.mois?.format(DATE_FORMAT),
};

describe('EtatDetteMois Service', () => {
  let service: EtatDetteMoisService;
  let httpMock: HttpTestingController;
  let expectedResult: IEtatDetteMois | IEtatDetteMois[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(EtatDetteMoisService);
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

    it('should create a EtatDetteMois', () => {
      const etatDetteMois = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(etatDetteMois).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a EtatDetteMois', () => {
      const etatDetteMois = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(etatDetteMois).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a EtatDetteMois', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of EtatDetteMois', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a EtatDetteMois', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEtatDetteMoisToCollectionIfMissing', () => {
      it('should add a EtatDetteMois to an empty array', () => {
        const etatDetteMois: IEtatDetteMois = sampleWithRequiredData;
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing([], etatDetteMois);
        expect(expectedResult).toEqual([etatDetteMois]);
      });

      it('should not add a EtatDetteMois to an array that contains it', () => {
        const etatDetteMois: IEtatDetteMois = sampleWithRequiredData;
        const etatDetteMoisCollection: IEtatDetteMois[] = [
          {
            ...etatDetteMois,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing(etatDetteMoisCollection, etatDetteMois);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a EtatDetteMois to an array that doesn't contain it", () => {
        const etatDetteMois: IEtatDetteMois = sampleWithRequiredData;
        const etatDetteMoisCollection: IEtatDetteMois[] = [sampleWithPartialData];
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing(etatDetteMoisCollection, etatDetteMois);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(etatDetteMois);
      });

      it('should add only unique EtatDetteMois to an array', () => {
        const etatDetteMoisArray: IEtatDetteMois[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const etatDetteMoisCollection: IEtatDetteMois[] = [sampleWithRequiredData];
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing(etatDetteMoisCollection, ...etatDetteMoisArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const etatDetteMois: IEtatDetteMois = sampleWithRequiredData;
        const etatDetteMois2: IEtatDetteMois = sampleWithPartialData;
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing([], etatDetteMois, etatDetteMois2);
        expect(expectedResult).toEqual([etatDetteMois, etatDetteMois2]);
      });

      it('should accept null and undefined values', () => {
        const etatDetteMois: IEtatDetteMois = sampleWithRequiredData;
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing([], null, etatDetteMois, undefined);
        expect(expectedResult).toEqual([etatDetteMois]);
      });

      it('should return initial array if no EtatDetteMois is added', () => {
        const etatDetteMoisCollection: IEtatDetteMois[] = [sampleWithRequiredData];
        expectedResult = service.addEtatDetteMoisToCollectionIfMissing(etatDetteMoisCollection, undefined, null);
        expect(expectedResult).toEqual(etatDetteMoisCollection);
      });
    });

    describe('compareEtatDetteMois', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEtatDetteMois(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 1728 };
        const entity2 = null;

        const compareResult1 = service.compareEtatDetteMois(entity1, entity2);
        const compareResult2 = service.compareEtatDetteMois(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 1728 };
        const entity2 = { id: 4137 };

        const compareResult1 = service.compareEtatDetteMois(entity1, entity2);
        const compareResult2 = service.compareEtatDetteMois(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 1728 };
        const entity2 = { id: 1728 };

        const compareResult1 = service.compareEtatDetteMois(entity1, entity2);
        const compareResult2 = service.compareEtatDetteMois(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
