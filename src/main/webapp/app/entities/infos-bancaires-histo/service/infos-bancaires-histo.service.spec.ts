import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IInfosBancairesHisto } from '../infos-bancaires-histo.model';
import {
  sampleWithFullData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithRequiredData,
} from '../infos-bancaires-histo.test-samples';

import { InfosBancairesHistoService, RestInfosBancairesHisto } from './infos-bancaires-histo.service';

const requireRestSample: RestInfosBancairesHisto = {
  ...sampleWithRequiredData,
  dtSignatureSepa: sampleWithRequiredData.dtSignatureSepa?.format(DATE_FORMAT),
};

describe('InfosBancairesHisto Service', () => {
  let service: InfosBancairesHistoService;
  let httpMock: HttpTestingController;
  let expectedResult: IInfosBancairesHisto | IInfosBancairesHisto[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(InfosBancairesHistoService);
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

    it('should create a InfosBancairesHisto', () => {
      const infosBancairesHisto = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(infosBancairesHisto).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a InfosBancairesHisto', () => {
      const infosBancairesHisto = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(infosBancairesHisto).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a InfosBancairesHisto', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of InfosBancairesHisto', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a InfosBancairesHisto', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addInfosBancairesHistoToCollectionIfMissing', () => {
      it('should add a InfosBancairesHisto to an empty array', () => {
        const infosBancairesHisto: IInfosBancairesHisto = sampleWithRequiredData;
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing([], infosBancairesHisto);
        expect(expectedResult).toEqual([infosBancairesHisto]);
      });

      it('should not add a InfosBancairesHisto to an array that contains it', () => {
        const infosBancairesHisto: IInfosBancairesHisto = sampleWithRequiredData;
        const infosBancairesHistoCollection: IInfosBancairesHisto[] = [
          {
            ...infosBancairesHisto,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing(infosBancairesHistoCollection, infosBancairesHisto);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a InfosBancairesHisto to an array that doesn't contain it", () => {
        const infosBancairesHisto: IInfosBancairesHisto = sampleWithRequiredData;
        const infosBancairesHistoCollection: IInfosBancairesHisto[] = [sampleWithPartialData];
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing(infosBancairesHistoCollection, infosBancairesHisto);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(infosBancairesHisto);
      });

      it('should add only unique InfosBancairesHisto to an array', () => {
        const infosBancairesHistoArray: IInfosBancairesHisto[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const infosBancairesHistoCollection: IInfosBancairesHisto[] = [sampleWithRequiredData];
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing(infosBancairesHistoCollection, ...infosBancairesHistoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const infosBancairesHisto: IInfosBancairesHisto = sampleWithRequiredData;
        const infosBancairesHisto2: IInfosBancairesHisto = sampleWithPartialData;
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing([], infosBancairesHisto, infosBancairesHisto2);
        expect(expectedResult).toEqual([infosBancairesHisto, infosBancairesHisto2]);
      });

      it('should accept null and undefined values', () => {
        const infosBancairesHisto: IInfosBancairesHisto = sampleWithRequiredData;
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing([], null, infosBancairesHisto, undefined);
        expect(expectedResult).toEqual([infosBancairesHisto]);
      });

      it('should return initial array if no InfosBancairesHisto is added', () => {
        const infosBancairesHistoCollection: IInfosBancairesHisto[] = [sampleWithRequiredData];
        expectedResult = service.addInfosBancairesHistoToCollectionIfMissing(infosBancairesHistoCollection, undefined, null);
        expect(expectedResult).toEqual(infosBancairesHistoCollection);
      });
    });

    describe('compareInfosBancairesHisto', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareInfosBancairesHisto(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 28516 };
        const entity2 = null;

        const compareResult1 = service.compareInfosBancairesHisto(entity1, entity2);
        const compareResult2 = service.compareInfosBancairesHisto(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 28516 };
        const entity2 = { id: 12345 };

        const compareResult1 = service.compareInfosBancairesHisto(entity1, entity2);
        const compareResult2 = service.compareInfosBancairesHisto(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 28516 };
        const entity2 = { id: 28516 };

        const compareResult1 = service.compareInfosBancairesHisto(entity1, entity2);
        const compareResult2 = service.compareInfosBancairesHisto(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
