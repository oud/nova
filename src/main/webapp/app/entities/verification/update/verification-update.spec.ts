import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { VerificationService } from '../service/verification.service';
import { IVerification } from '../verification.model';

import { VerificationFormService } from './verification-form.service';
import { VerificationUpdate } from './verification-update';

describe('Verification Management Update Component', () => {
  let comp: VerificationUpdate;
  let fixture: ComponentFixture<VerificationUpdate>;
  let activatedRoute: ActivatedRoute;
  let verificationFormService: VerificationFormService;
  let verificationService: VerificationService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(VerificationUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    verificationFormService = TestBed.inject(VerificationFormService);
    verificationService = TestBed.inject(VerificationService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const verification: IVerification = { id: 16403 };

      activatedRoute.data = of({ verification });
      comp.ngOnInit();

      expect(comp.verification).toEqual(verification);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IVerification>>();
      const verification = { id: 21234 };
      jest.spyOn(verificationFormService, 'getVerification').mockReturnValue(verification);
      jest.spyOn(verificationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ verification });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: verification }));
      saveSubject.complete();

      // THEN
      expect(verificationFormService.getVerification).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(verificationService.update).toHaveBeenCalledWith(expect.objectContaining(verification));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IVerification>>();
      const verification = { id: 21234 };
      jest.spyOn(verificationFormService, 'getVerification').mockReturnValue({ id: null });
      jest.spyOn(verificationService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ verification: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: verification }));
      saveSubject.complete();

      // THEN
      expect(verificationFormService.getVerification).toHaveBeenCalled();
      expect(verificationService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IVerification>>();
      const verification = { id: 21234 };
      jest.spyOn(verificationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ verification });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(verificationService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
