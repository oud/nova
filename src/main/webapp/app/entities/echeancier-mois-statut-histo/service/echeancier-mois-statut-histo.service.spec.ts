import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';
import {
  sampleWithFullData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithRequiredData,
} from '../echeancier-mois-statut-histo.test-samples';

import { EcheancierMoisStatutHistoService } from './echeancier-mois-statut-histo.service';

const requireRestSample: IEcheancierMoisStatutHisto = {
  ...sampleWithRequiredData,
};

describe('EcheancierMoisStatutHisto Service', () => {
  let service: EcheancierMoisStatutHistoService;
  let httpMock: HttpTestingController;
  let expectedResult: IEcheancierMoisStatutHisto | IEcheancierMoisStatutHisto[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(EcheancierMoisStatutHistoService);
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

    it('should create a EcheancierMoisStatutHisto', () => {
      const echeancierMoisStatutHisto = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(echeancierMoisStatutHisto).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a EcheancierMoisStatutHisto', () => {
      const echeancierMoisStatutHisto = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(echeancierMoisStatutHisto).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a EcheancierMoisStatutHisto', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of EcheancierMoisStatutHisto', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a EcheancierMoisStatutHisto', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addEcheancierMoisStatutHistoToCollectionIfMissing', () => {
      it('should add a EcheancierMoisStatutHisto to an empty array', () => {
        const echeancierMoisStatutHisto: IEcheancierMoisStatutHisto = sampleWithRequiredData;
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing([], echeancierMoisStatutHisto);
        expect(expectedResult).toEqual([echeancierMoisStatutHisto]);
      });

      it('should not add a EcheancierMoisStatutHisto to an array that contains it', () => {
        const echeancierMoisStatutHisto: IEcheancierMoisStatutHisto = sampleWithRequiredData;
        const echeancierMoisStatutHistoCollection: IEcheancierMoisStatutHisto[] = [
          {
            ...echeancierMoisStatutHisto,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing(
          echeancierMoisStatutHistoCollection,
          echeancierMoisStatutHisto,
        );
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a EcheancierMoisStatutHisto to an array that doesn't contain it", () => {
        const echeancierMoisStatutHisto: IEcheancierMoisStatutHisto = sampleWithRequiredData;
        const echeancierMoisStatutHistoCollection: IEcheancierMoisStatutHisto[] = [sampleWithPartialData];
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing(
          echeancierMoisStatutHistoCollection,
          echeancierMoisStatutHisto,
        );
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(echeancierMoisStatutHisto);
      });

      it('should add only unique EcheancierMoisStatutHisto to an array', () => {
        const echeancierMoisStatutHistoArray: IEcheancierMoisStatutHisto[] = [
          sampleWithRequiredData,
          sampleWithPartialData,
          sampleWithFullData,
        ];
        const echeancierMoisStatutHistoCollection: IEcheancierMoisStatutHisto[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing(
          echeancierMoisStatutHistoCollection,
          ...echeancierMoisStatutHistoArray,
        );
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const echeancierMoisStatutHisto: IEcheancierMoisStatutHisto = sampleWithRequiredData;
        const echeancierMoisStatutHisto2: IEcheancierMoisStatutHisto = sampleWithPartialData;
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing(
          [],
          echeancierMoisStatutHisto,
          echeancierMoisStatutHisto2,
        );
        expect(expectedResult).toEqual([echeancierMoisStatutHisto, echeancierMoisStatutHisto2]);
      });

      it('should accept null and undefined values', () => {
        const echeancierMoisStatutHisto: IEcheancierMoisStatutHisto = sampleWithRequiredData;
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing([], null, echeancierMoisStatutHisto, undefined);
        expect(expectedResult).toEqual([echeancierMoisStatutHisto]);
      });

      it('should return initial array if no EcheancierMoisStatutHisto is added', () => {
        const echeancierMoisStatutHistoCollection: IEcheancierMoisStatutHisto[] = [sampleWithRequiredData];
        expectedResult = service.addEcheancierMoisStatutHistoToCollectionIfMissing(echeancierMoisStatutHistoCollection, undefined, null);
        expect(expectedResult).toEqual(echeancierMoisStatutHistoCollection);
      });
    });

    describe('compareEcheancierMoisStatutHisto', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareEcheancierMoisStatutHisto(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 25093 };
        const entity2 = null;

        const compareResult1 = service.compareEcheancierMoisStatutHisto(entity1, entity2);
        const compareResult2 = service.compareEcheancierMoisStatutHisto(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 25093 };
        const entity2 = { id: 24923 };

        const compareResult1 = service.compareEcheancierMoisStatutHisto(entity1, entity2);
        const compareResult2 = service.compareEcheancierMoisStatutHisto(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 25093 };
        const entity2 = { id: 25093 };

        const compareResult1 = service.compareEcheancierMoisStatutHisto(entity1, entity2);
        const compareResult2 = service.compareEcheancierMoisStatutHisto(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
