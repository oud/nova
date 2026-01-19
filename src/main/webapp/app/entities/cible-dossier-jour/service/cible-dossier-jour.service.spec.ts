import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ICibleDossierJour } from '../cible-dossier-jour.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../cible-dossier-jour.test-samples';

import { CibleDossierJourService } from './cible-dossier-jour.service';

const requireRestSample: ICibleDossierJour = {
  ...sampleWithRequiredData,
};

describe('CibleDossierJour Service', () => {
  let service: CibleDossierJourService;
  let httpMock: HttpTestingController;
  let expectedResult: ICibleDossierJour | ICibleDossierJour[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(CibleDossierJourService);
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

    it('should create a CibleDossierJour', () => {
      const cibleDossierJour = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(cibleDossierJour).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a CibleDossierJour', () => {
      const cibleDossierJour = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(cibleDossierJour).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a CibleDossierJour', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of CibleDossierJour', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a CibleDossierJour', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addCibleDossierJourToCollectionIfMissing', () => {
      it('should add a CibleDossierJour to an empty array', () => {
        const cibleDossierJour: ICibleDossierJour = sampleWithRequiredData;
        expectedResult = service.addCibleDossierJourToCollectionIfMissing([], cibleDossierJour);
        expect(expectedResult).toEqual([cibleDossierJour]);
      });

      it('should not add a CibleDossierJour to an array that contains it', () => {
        const cibleDossierJour: ICibleDossierJour = sampleWithRequiredData;
        const cibleDossierJourCollection: ICibleDossierJour[] = [
          {
            ...cibleDossierJour,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addCibleDossierJourToCollectionIfMissing(cibleDossierJourCollection, cibleDossierJour);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a CibleDossierJour to an array that doesn't contain it", () => {
        const cibleDossierJour: ICibleDossierJour = sampleWithRequiredData;
        const cibleDossierJourCollection: ICibleDossierJour[] = [sampleWithPartialData];
        expectedResult = service.addCibleDossierJourToCollectionIfMissing(cibleDossierJourCollection, cibleDossierJour);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(cibleDossierJour);
      });

      it('should add only unique CibleDossierJour to an array', () => {
        const cibleDossierJourArray: ICibleDossierJour[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const cibleDossierJourCollection: ICibleDossierJour[] = [sampleWithRequiredData];
        expectedResult = service.addCibleDossierJourToCollectionIfMissing(cibleDossierJourCollection, ...cibleDossierJourArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const cibleDossierJour: ICibleDossierJour = sampleWithRequiredData;
        const cibleDossierJour2: ICibleDossierJour = sampleWithPartialData;
        expectedResult = service.addCibleDossierJourToCollectionIfMissing([], cibleDossierJour, cibleDossierJour2);
        expect(expectedResult).toEqual([cibleDossierJour, cibleDossierJour2]);
      });

      it('should accept null and undefined values', () => {
        const cibleDossierJour: ICibleDossierJour = sampleWithRequiredData;
        expectedResult = service.addCibleDossierJourToCollectionIfMissing([], null, cibleDossierJour, undefined);
        expect(expectedResult).toEqual([cibleDossierJour]);
      });

      it('should return initial array if no CibleDossierJour is added', () => {
        const cibleDossierJourCollection: ICibleDossierJour[] = [sampleWithRequiredData];
        expectedResult = service.addCibleDossierJourToCollectionIfMissing(cibleDossierJourCollection, undefined, null);
        expect(expectedResult).toEqual(cibleDossierJourCollection);
      });
    });

    describe('compareCibleDossierJour', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareCibleDossierJour(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 26180 };
        const entity2 = null;

        const compareResult1 = service.compareCibleDossierJour(entity1, entity2);
        const compareResult2 = service.compareCibleDossierJour(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 26180 };
        const entity2 = { id: 1318 };

        const compareResult1 = service.compareCibleDossierJour(entity1, entity2);
        const compareResult2 = service.compareCibleDossierJour(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 26180 };
        const entity2 = { id: 26180 };

        const compareResult1 = service.compareCibleDossierJour(entity1, entity2);
        const compareResult2 = service.compareCibleDossierJour(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
