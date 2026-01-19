import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { ISituationPro } from '../situation-pro.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../situation-pro.test-samples';

import { RestSituationPro, SituationProService } from './situation-pro.service';

const requireRestSample: RestSituationPro = {
  ...sampleWithRequiredData,
  dateDebut: sampleWithRequiredData.dateDebut?.format(DATE_FORMAT),
  dateFin: sampleWithRequiredData.dateFin?.format(DATE_FORMAT),
};

describe('SituationPro Service', () => {
  let service: SituationProService;
  let httpMock: HttpTestingController;
  let expectedResult: ISituationPro | ISituationPro[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(SituationProService);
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

    it('should create a SituationPro', () => {
      const situationPro = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(situationPro).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a SituationPro', () => {
      const situationPro = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(situationPro).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a SituationPro', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of SituationPro', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a SituationPro', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addSituationProToCollectionIfMissing', () => {
      it('should add a SituationPro to an empty array', () => {
        const situationPro: ISituationPro = sampleWithRequiredData;
        expectedResult = service.addSituationProToCollectionIfMissing([], situationPro);
        expect(expectedResult).toEqual([situationPro]);
      });

      it('should not add a SituationPro to an array that contains it', () => {
        const situationPro: ISituationPro = sampleWithRequiredData;
        const situationProCollection: ISituationPro[] = [
          {
            ...situationPro,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addSituationProToCollectionIfMissing(situationProCollection, situationPro);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a SituationPro to an array that doesn't contain it", () => {
        const situationPro: ISituationPro = sampleWithRequiredData;
        const situationProCollection: ISituationPro[] = [sampleWithPartialData];
        expectedResult = service.addSituationProToCollectionIfMissing(situationProCollection, situationPro);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(situationPro);
      });

      it('should add only unique SituationPro to an array', () => {
        const situationProArray: ISituationPro[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const situationProCollection: ISituationPro[] = [sampleWithRequiredData];
        expectedResult = service.addSituationProToCollectionIfMissing(situationProCollection, ...situationProArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const situationPro: ISituationPro = sampleWithRequiredData;
        const situationPro2: ISituationPro = sampleWithPartialData;
        expectedResult = service.addSituationProToCollectionIfMissing([], situationPro, situationPro2);
        expect(expectedResult).toEqual([situationPro, situationPro2]);
      });

      it('should accept null and undefined values', () => {
        const situationPro: ISituationPro = sampleWithRequiredData;
        expectedResult = service.addSituationProToCollectionIfMissing([], null, situationPro, undefined);
        expect(expectedResult).toEqual([situationPro]);
      });

      it('should return initial array if no SituationPro is added', () => {
        const situationProCollection: ISituationPro[] = [sampleWithRequiredData];
        expectedResult = service.addSituationProToCollectionIfMissing(situationProCollection, undefined, null);
        expect(expectedResult).toEqual(situationProCollection);
      });
    });

    describe('compareSituationPro', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareSituationPro(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 22274 };
        const entity2 = null;

        const compareResult1 = service.compareSituationPro(entity1, entity2);
        const compareResult2 = service.compareSituationPro(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 22274 };
        const entity2 = { id: 16522 };

        const compareResult1 = service.compareSituationPro(entity1, entity2);
        const compareResult2 = service.compareSituationPro(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 22274 };
        const entity2 = { id: 22274 };

        const compareResult1 = service.compareSituationPro(entity1, entity2);
        const compareResult2 = service.compareSituationPro(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
