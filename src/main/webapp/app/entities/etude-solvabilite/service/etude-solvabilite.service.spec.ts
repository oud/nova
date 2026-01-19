import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IEtudeSolvabilite } from '../etude-solvabilite.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../etude-solvabilite.test-samples';

import { EtudeSolvabiliteService } from './etude-solvabilite.service';

const requireRestSample: IEtudeSolvabilite = {
  ...sampleWithRequiredData,
};

describe('EtudeSolvabilite Service', () => {
  let service: EtudeSolvabiliteService;
  let httpMock: HttpTestingController;
  let expectedResult: IEtudeSolvabilite | IEtudeSolvabilite[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(EtudeSolvabiliteService);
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

    it('should create a EtudeSolvabilite', () => {
      const etudeSolvabilite = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(etudeSolvabilite).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a EtudeSolvabilite', () => {
      const etudeSolvabilite = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(etudeSolvabilite).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a EtudeSolvabilite', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of EtudeSolvabilite', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a EtudeSolvabilite', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEtudeSolvabiliteToCollectionIfMissing', () => {
      it('should add a EtudeSolvabilite to an empty array', () => {
        const etudeSolvabilite: IEtudeSolvabilite = sampleWithRequiredData;
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing([], etudeSolvabilite);
        expect(expectedResult).toEqual([etudeSolvabilite]);
      });

      it('should not add a EtudeSolvabilite to an array that contains it', () => {
        const etudeSolvabilite: IEtudeSolvabilite = sampleWithRequiredData;
        const etudeSolvabiliteCollection: IEtudeSolvabilite[] = [
          {
            ...etudeSolvabilite,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing(etudeSolvabiliteCollection, etudeSolvabilite);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a EtudeSolvabilite to an array that doesn't contain it", () => {
        const etudeSolvabilite: IEtudeSolvabilite = sampleWithRequiredData;
        const etudeSolvabiliteCollection: IEtudeSolvabilite[] = [sampleWithPartialData];
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing(etudeSolvabiliteCollection, etudeSolvabilite);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(etudeSolvabilite);
      });

      it('should add only unique EtudeSolvabilite to an array', () => {
        const etudeSolvabiliteArray: IEtudeSolvabilite[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const etudeSolvabiliteCollection: IEtudeSolvabilite[] = [sampleWithRequiredData];
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing(etudeSolvabiliteCollection, ...etudeSolvabiliteArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const etudeSolvabilite: IEtudeSolvabilite = sampleWithRequiredData;
        const etudeSolvabilite2: IEtudeSolvabilite = sampleWithPartialData;
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing([], etudeSolvabilite, etudeSolvabilite2);
        expect(expectedResult).toEqual([etudeSolvabilite, etudeSolvabilite2]);
      });

      it('should accept null and undefined values', () => {
        const etudeSolvabilite: IEtudeSolvabilite = sampleWithRequiredData;
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing([], null, etudeSolvabilite, undefined);
        expect(expectedResult).toEqual([etudeSolvabilite]);
      });

      it('should return initial array if no EtudeSolvabilite is added', () => {
        const etudeSolvabiliteCollection: IEtudeSolvabilite[] = [sampleWithRequiredData];
        expectedResult = service.addEtudeSolvabiliteToCollectionIfMissing(etudeSolvabiliteCollection, undefined, null);
        expect(expectedResult).toEqual(etudeSolvabiliteCollection);
      });
    });

    describe('compareEtudeSolvabilite', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEtudeSolvabilite(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 7235 };
        const entity2 = null;

        const compareResult1 = service.compareEtudeSolvabilite(entity1, entity2);
        const compareResult2 = service.compareEtudeSolvabilite(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 7235 };
        const entity2 = { id: 30334 };

        const compareResult1 = service.compareEtudeSolvabilite(entity1, entity2);
        const compareResult2 = service.compareEtudeSolvabilite(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 7235 };
        const entity2 = { id: 7235 };

        const compareResult1 = service.compareEtudeSolvabilite(entity1, entity2);
        const compareResult2 = service.compareEtudeSolvabilite(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
