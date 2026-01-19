import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IPersonne } from 'app/entities/personne/personne.model';
import { PersonneService } from 'app/entities/personne/service/personne.service';
import { TitreExecutoireService } from 'app/entities/titre-executoire/service/titre-executoire.service';
import { ITitreExecutoire } from 'app/entities/titre-executoire/titre-executoire.model';
import { IBeneficiaire } from '../beneficiaire.model';
import { BeneficiaireService } from '../service/beneficiaire.service';

import { BeneficiaireFormService } from './beneficiaire-form.service';
import { BeneficiaireUpdate } from './beneficiaire-update';

describe('Beneficiaire Management Update Component', () => {
  let comp: BeneficiaireUpdate;
  let fixture: ComponentFixture<BeneficiaireUpdate>;
  let activatedRoute: ActivatedRoute;
  let beneficiaireFormService: BeneficiaireFormService;
  let beneficiaireService: BeneficiaireService;
  let titreExecutoireService: TitreExecutoireService;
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

    fixture = TestBed.createComponent(BeneficiaireUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    beneficiaireFormService = TestBed.inject(BeneficiaireFormService);
    beneficiaireService = TestBed.inject(BeneficiaireService);
    titreExecutoireService = TestBed.inject(TitreExecutoireService);
    personneService = TestBed.inject(PersonneService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call TitreExecutoire query and add missing value', () => {
      const beneficiaire: IBeneficiaire = { id: 901 };
      const titreExecutoire: ITitreExecutoire = { id: 4404 };
      beneficiaire.titreExecutoire = titreExecutoire;

      const titreExecutoireCollection: ITitreExecutoire[] = [{ id: 4404 }];
      jest.spyOn(titreExecutoireService, 'query').mockReturnValue(of(new HttpResponse({ body: titreExecutoireCollection })));
      const additionalTitreExecutoires = [titreExecutoire];
      const expectedCollection: ITitreExecutoire[] = [...additionalTitreExecutoires, ...titreExecutoireCollection];
      jest.spyOn(titreExecutoireService, 'addTitreExecutoireToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ beneficiaire });
      comp.ngOnInit();

      expect(titreExecutoireService.query).toHaveBeenCalled();
      expect(titreExecutoireService.addTitreExecutoireToCollectionIfMissing).toHaveBeenCalledWith(
        titreExecutoireCollection,
        ...additionalTitreExecutoires.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.titreExecutoiresSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Personne query and add missing value', () => {
      const beneficiaire: IBeneficiaire = { id: 901 };
      const personne: IPersonne = { id: 31648 };
      beneficiaire.personne = personne;

      const personneCollection: IPersonne[] = [{ id: 31648 }];
      jest.spyOn(personneService, 'query').mockReturnValue(of(new HttpResponse({ body: personneCollection })));
      const additionalPersonnes = [personne];
      const expectedCollection: IPersonne[] = [...additionalPersonnes, ...personneCollection];
      jest.spyOn(personneService, 'addPersonneToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ beneficiaire });
      comp.ngOnInit();

      expect(personneService.query).toHaveBeenCalled();
      expect(personneService.addPersonneToCollectionIfMissing).toHaveBeenCalledWith(
        personneCollection,
        ...additionalPersonnes.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.personnesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const beneficiaire: IBeneficiaire = { id: 901 };
      const titreExecutoire: ITitreExecutoire = { id: 4404 };
      beneficiaire.titreExecutoire = titreExecutoire;
      const personne: IPersonne = { id: 31648 };
      beneficiaire.personne = personne;

      activatedRoute.data = of({ beneficiaire });
      comp.ngOnInit();

      expect(comp.titreExecutoiresSharedCollection()).toContainEqual(titreExecutoire);
      expect(comp.personnesSharedCollection()).toContainEqual(personne);
      expect(comp.beneficiaire).toEqual(beneficiaire);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IBeneficiaire>>();
      const beneficiaire = { id: 16959 };
      jest.spyOn(beneficiaireFormService, 'getBeneficiaire').mockReturnValue(beneficiaire);
      jest.spyOn(beneficiaireService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ beneficiaire });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: beneficiaire }));
      saveSubject.complete();

      // THEN
      expect(beneficiaireFormService.getBeneficiaire).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(beneficiaireService.update).toHaveBeenCalledWith(expect.objectContaining(beneficiaire));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IBeneficiaire>>();
      const beneficiaire = { id: 16959 };
      jest.spyOn(beneficiaireFormService, 'getBeneficiaire').mockReturnValue({ id: null });
      jest.spyOn(beneficiaireService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ beneficiaire: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: beneficiaire }));
      saveSubject.complete();

      // THEN
      expect(beneficiaireFormService.getBeneficiaire).toHaveBeenCalled();
      expect(beneficiaireService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IBeneficiaire>>();
      const beneficiaire = { id: 16959 };
      jest.spyOn(beneficiaireService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ beneficiaire });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(beneficiaireService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareTitreExecutoire', () => {
      it('should forward to titreExecutoireService', () => {
        const entity = { id: 4404 };
        const entity2 = { id: 20057 };
        jest.spyOn(titreExecutoireService, 'compareTitreExecutoire');
        comp.compareTitreExecutoire(entity, entity2);
        expect(titreExecutoireService.compareTitreExecutoire).toHaveBeenCalledWith(entity, entity2);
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
