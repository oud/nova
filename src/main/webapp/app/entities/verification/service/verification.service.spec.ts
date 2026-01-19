import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DATE_FORMAT } from 'app/config/input.constants';
import { IVerification } from '../verification.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../verification.test-samples';

import { RestVerification, VerificationService } from './verification.service';

const requireRestSample: RestVerification = {
  ...sampleWithRequiredData,
  dateVerif: sampleWithRequiredData.dateVerif?.format(DATE_FORMAT),
  dateEligible: sampleWithRequiredData.dateEligible?.format(DATE_FORMAT),
};

describe('Verification Service', () => {
  let service: VerificationService;
  let httpMock: HttpTestingController;
  let expectedResult: IVerification | IVerification[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(VerificationService);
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

    it('should create a Verification', () => {
      const verification = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(verification).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Verification', () => {
      const verification = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(verification).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Verification', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Verification', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Verification', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addVerificationToCollectionIfMissing', () => {
      it('should add a Verification to an empty array', () => {
        const verification: IVerification = sampleWithRequiredData;
        expectedResult = service.addVerificationToCollectionIfMissing([], verification);
        expect(expectedResult).toEqual([verification]);
      });

      it('should not add a Verification to an array that contains it', () => {
        const verification: IVerification = sampleWithRequiredData;
        const verificationCollection: IVerification[] = [
          {
            ...verification,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addVerificationToCollectionIfMissing(verificationCollection, verification);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Verification to an array that doesn't contain it", () => {
        const verification: IVerification = sampleWithRequiredData;
        const verificationCollection: IVerification[] = [sampleWithPartialData];
        expectedResult = service.addVerificationToCollectionIfMissing(verificationCollection, verification);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(verification);
      });

      it('should add only unique Verification to an array', () => {
        const verificationArray: IVerification[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const verificationCollection: IVerification[] = [sampleWithRequiredData];
        expectedResult = service.addVerificationToCollectionIfMissing(verificationCollection, ...verificationArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const verification: IVerification = sampleWithRequiredData;
        const verification2: IVerification = sampleWithPartialData;
        expectedResult = service.addVerificationToCollectionIfMissing([], verification, verification2);
        expect(expectedResult).toEqual([verification, verification2]);
      });

      it('should accept null and undefined values', () => {
        const verification: IVerification = sampleWithRequiredData;
        expectedResult = service.addVerificationToCollectionIfMissing([], null, verification, undefined);
        expect(expectedResult).toEqual([verification]);
      });

      it('should return initial array if no Verification is added', () => {
        const verificationCollection: IVerification[] = [sampleWithRequiredData];
        expectedResult = service.addVerificationToCollectionIfMissing(verificationCollection, undefined, null);
        expect(expectedResult).toEqual(verificationCollection);
      });
    });

    describe('compareVerification', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareVerification(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 21234 };
        const entity2 = null;

        const compareResult1 = service.compareVerification(entity1, entity2);
        const compareResult2 = service.compareVerification(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 21234 };
        const entity2 = { id: 16403 };

        const compareResult1 = service.compareVerification(entity1, entity2);
        const compareResult2 = service.compareVerification(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 21234 };
        const entity2 = { id: 21234 };

        const compareResult1 = service.compareVerification(entity1, entity2);
        const compareResult2 = service.compareVerification(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
