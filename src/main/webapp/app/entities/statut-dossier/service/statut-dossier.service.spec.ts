import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IStatutDossier } from '../statut-dossier.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../statut-dossier.test-samples';

import { StatutDossierService } from './statut-dossier.service';

const requireRestSample: IStatutDossier = {
  ...sampleWithRequiredData,
};

describe('StatutDossier Service', () => {
  let service: StatutDossierService;
  let httpMock: HttpTestingController;
  let expectedResult: IStatutDossier | IStatutDossier[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(StatutDossierService);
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

    it('should create a StatutDossier', () => {
      const statutDossier = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(statutDossier).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a StatutDossier', () => {
      const statutDossier = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(statutDossier).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a StatutDossier', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of StatutDossier', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a StatutDossier', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addStatutDossierToCollectionIfMissing', () => {
      it('should add a StatutDossier to an empty array', () => {
        const statutDossier: IStatutDossier = sampleWithRequiredData;
        expectedResult = service.addStatutDossierToCollectionIfMissing([], statutDossier);
        expect(expectedResult).toEqual([statutDossier]);
      });

      it('should not add a StatutDossier to an array that contains it', () => {
        const statutDossier: IStatutDossier = sampleWithRequiredData;
        const statutDossierCollection: IStatutDossier[] = [
          {
            ...statutDossier,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addStatutDossierToCollectionIfMissing(statutDossierCollection, statutDossier);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a StatutDossier to an array that doesn't contain it", () => {
        const statutDossier: IStatutDossier = sampleWithRequiredData;
        const statutDossierCollection: IStatutDossier[] = [sampleWithPartialData];
        expectedResult = service.addStatutDossierToCollectionIfMissing(statutDossierCollection, statutDossier);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(statutDossier);
      });

      it('should add only unique StatutDossier to an array', () => {
        const statutDossierArray: IStatutDossier[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const statutDossierCollection: IStatutDossier[] = [sampleWithRequiredData];
        expectedResult = service.addStatutDossierToCollectionIfMissing(statutDossierCollection, ...statutDossierArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const statutDossier: IStatutDossier = sampleWithRequiredData;
        const statutDossier2: IStatutDossier = sampleWithPartialData;
        expectedResult = service.addStatutDossierToCollectionIfMissing([], statutDossier, statutDossier2);
        expect(expectedResult).toEqual([statutDossier, statutDossier2]);
      });

      it('should accept null and undefined values', () => {
        const statutDossier: IStatutDossier = sampleWithRequiredData;
        expectedResult = service.addStatutDossierToCollectionIfMissing([], null, statutDossier, undefined);
        expect(expectedResult).toEqual([statutDossier]);
      });

      it('should return initial array if no StatutDossier is added', () => {
        const statutDossierCollection: IStatutDossier[] = [sampleWithRequiredData];
        expectedResult = service.addStatutDossierToCollectionIfMissing(statutDossierCollection, undefined, null);
        expect(expectedResult).toEqual(statutDossierCollection);
      });
    });

    describe('compareStatutDossier', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareStatutDossier(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 4096 };
        const entity2 = null;

        const compareResult1 = service.compareStatutDossier(entity1, entity2);
        const compareResult2 = service.compareStatutDossier(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 4096 };
        const entity2 = { id: 9110 };

        const compareResult1 = service.compareStatutDossier(entity1, entity2);
        const compareResult2 = service.compareStatutDossier(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 4096 };
        const entity2 = { id: 4096 };

        const compareResult1 = service.compareStatutDossier(entity1, entity2);
        const compareResult2 = service.compareStatutDossier(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
