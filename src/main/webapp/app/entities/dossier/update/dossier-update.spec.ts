import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IPersonne } from 'app/entities/personne/personne.model';
import { PersonneService } from 'app/entities/personne/service/personne.service';
import { VerificationService } from 'app/entities/verification/service/verification.service';
import { IVerification } from 'app/entities/verification/verification.model';
import { IDossier } from '../dossier.model';
import { DossierService } from '../service/dossier.service';

import { DossierFormService } from './dossier-form.service';
import { DossierUpdate } from './dossier-update';

describe('Dossier Management Update Component', () => {
  let comp: DossierUpdate;
  let fixture: ComponentFixture<DossierUpdate>;
  let activatedRoute: ActivatedRoute;
  let dossierFormService: DossierFormService;
  let dossierService: DossierService;
  let verificationService: VerificationService;
  let personneService: PersonneService;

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

    fixture = TestBed.createComponent(DossierUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    dossierFormService = TestBed.inject(DossierFormService);
    dossierService = TestBed.inject(DossierService);
    verificationService = TestBed.inject(VerificationService);
    personneService = TestBed.inject(PersonneService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call verification query and add missing value', () => {
      const dossier: IDossier = { id: 13501 };
      const verification: IVerification = { id: 21234 };
      dossier.verification = verification;

      const verificationCollection: IVerification[] = [{ id: 21234 }];
      jest.spyOn(verificationService, 'query').mockReturnValue(of(new HttpResponse({ body: verificationCollection })));
      const expectedCollection: IVerification[] = [verification, ...verificationCollection];
      jest.spyOn(verificationService, 'addVerificationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ dossier });
      comp.ngOnInit();

      expect(verificationService.query).toHaveBeenCalled();
      expect(verificationService.addVerificationToCollectionIfMissing).toHaveBeenCalledWith(verificationCollection, verification);
      expect(comp.verificationsCollection()).toEqual(expectedCollection);
    });

    it('should call Personne query and add missing value', () => {
      const dossier: IDossier = { id: 13501 };
      const debiteur: IPersonne = { id: 31648 };
      dossier.debiteur = debiteur;
      const creancier: IPersonne = { id: 31648 };
      dossier.creancier = creancier;

      const personneCollection: IPersonne[] = [{ id: 31648 }];
      jest.spyOn(personneService, 'query').mockReturnValue(of(new HttpResponse({ body: personneCollection })));
      const additionalPersonnes = [debiteur, creancier];
      const expectedCollection: IPersonne[] = [...additionalPersonnes, ...personneCollection];
      jest.spyOn(personneService, 'addPersonneToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ dossier });
      comp.ngOnInit();

      expect(personneService.query).toHaveBeenCalled();
      expect(personneService.addPersonneToCollectionIfMissing).toHaveBeenCalledWith(
        personneCollection,
        ...additionalPersonnes.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.personnesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const dossier: IDossier = { id: 13501 };
      const verification: IVerification = { id: 21234 };
      dossier.verification = verification;
      const debiteur: IPersonne = { id: 31648 };
      dossier.debiteur = debiteur;
      const creancier: IPersonne = { id: 31648 };
      dossier.creancier = creancier;

      activatedRoute.data = of({ dossier });
      comp.ngOnInit();

      expect(comp.verificationsCollection()).toContainEqual(verification);
      expect(comp.personnesSharedCollection()).toContainEqual(debiteur);
      expect(comp.personnesSharedCollection()).toContainEqual(creancier);
      expect(comp.dossier).toEqual(dossier);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDossier>>();
      const dossier = { id: 13043 };
      jest.spyOn(dossierFormService, 'getDossier').mockReturnValue(dossier);
      jest.spyOn(dossierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dossier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: dossier }));
      saveSubject.complete();

      // THEN
      expect(dossierFormService.getDossier).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(dossierService.update).toHaveBeenCalledWith(expect.objectContaining(dossier));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDossier>>();
      const dossier = { id: 13043 };
      jest.spyOn(dossierFormService, 'getDossier').mockReturnValue({ id: null });
      jest.spyOn(dossierService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dossier: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: dossier }));
      saveSubject.complete();

      // THEN
      expect(dossierFormService.getDossier).toHaveBeenCalled();
      expect(dossierService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDossier>>();
      const dossier = { id: 13043 };
      jest.spyOn(dossierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ dossier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(dossierService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareVerification', () => {
      it('should forward to verificationService', () => {
        const entity = { id: 21234 };
        const entity2 = { id: 16403 };
        jest.spyOn(verificationService, 'compareVerification');
        comp.compareVerification(entity, entity2);
        expect(verificationService.compareVerification).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('comparePersonne', () => {
      it('should forward to personneService', () => {
        const entity = { id: 31648 };
        const entity2 = { id: 2921 };
        jest.spyOn(personneService, 'comparePersonne');
        comp.comparePersonne(entity, entity2);
        expect(personneService.comparePersonne).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
