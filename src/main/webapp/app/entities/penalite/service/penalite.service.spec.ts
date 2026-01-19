import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IPenalite } from '../penalite.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../penalite.test-samples';

import { PenaliteService, RestPenalite } from './penalite.service';

const requireRestSample: RestPenalite = {
  ...sampleWithRequiredData,
  dtPenalite: sampleWithRequiredData.dtPenalite?.format(DATE_FORMAT),
  dtLimite: sampleWithRequiredData.dtLimite?.format(DATE_FORMAT),
  dtRecours: sampleWithRequiredData.dtRecours?.format(DATE_FORMAT),
  dtDecisionRemise: sampleWithRequiredData.dtDecisionRemise?.format(DATE_FORMAT),
  dtAnnulation: sampleWithRequiredData.dtAnnulation?.format(DATE_FORMAT),
  dtAnnulationRemise: sampleWithRequiredData.dtAnnulationRemise?.format(DATE_FORMAT),
};

describe('Penalite Service', () => {
  let service: PenaliteService;
  let httpMock: HttpTestingController;
  let expectedResult: IPenalite | IPenalite[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(PenaliteService);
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

    it('should create a Penalite', () => {
      const penalite = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(penalite).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Penalite', () => {
      const penalite = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(penalite).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Penalite', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Penalite', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Penalite', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addPenaliteToCollectionIfMissing', () => {
      it('should add a Penalite to an empty array', () => {
        const penalite: IPenalite = sampleWithRequiredData;
        expectedResult = service.addPenaliteToCollectionIfMissing([], penalite);
        expect(expectedResult).toEqual([penalite]);
      });

      it('should not add a Penalite to an array that contains it', () => {
        const penalite: IPenalite = sampleWithRequiredData;
        const penaliteCollection: IPenalite[] = [
          {
            ...penalite,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addPenaliteToCollectionIfMissing(penaliteCollection, penalite);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Penalite to an array that doesn't contain it", () => {
        const penalite: IPenalite = sampleWithRequiredData;
        const penaliteCollection: IPenalite[] = [sampleWithPartialData];
        expectedResult = service.addPenaliteToCollectionIfMissing(penaliteCollection, penalite);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(penalite);
      });

      it('should add only unique Penalite to an array', () => {
        const penaliteArray: IPenalite[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const penaliteCollection: IPenalite[] = [sampleWithRequiredData];
        expectedResult = service.addPenaliteToCollectionIfMissing(penaliteCollection, ...penaliteArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const penalite: IPenalite = sampleWithRequiredData;
        const penalite2: IPenalite = sampleWithPartialData;
        expectedResult = service.addPenaliteToCollectionIfMissing([], penalite, penalite2);
        expect(expectedResult).toEqual([penalite, penalite2]);
      });

      it('should accept null and undefined values', () => {
        const penalite: IPenalite = sampleWithRequiredData;
        expectedResult = service.addPenaliteToCollectionIfMissing([], null, penalite, undefined);
        expect(expectedResult).toEqual([penalite]);
      });

      it('should return initial array if no Penalite is added', () => {
        const penaliteCollection: IPenalite[] = [sampleWithRequiredData];
        expectedResult = service.addPenaliteToCollectionIfMissing(penaliteCollection, undefined, null);
        expect(expectedResult).toEqual(penaliteCollection);
      });
    });

    describe('comparePenalite', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.comparePenalite(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 30588 };
        const entity2 = null;

        const compareResult1 = service.comparePenalite(entity1, entity2);
        const compareResult2 = service.comparePenalite(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 30588 };
        const entity2 = { id: 12058 };

        const compareResult1 = service.comparePenalite(entity1, entity2);
        const compareResult2 = service.comparePenalite(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 30588 };
        const entity2 = { id: 30588 };

        const compareResult1 = service.comparePenalite(entity1, entity2);
        const compareResult2 = service.comparePenalite(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
