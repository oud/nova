import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IPersonne } from 'app/entities/personne/personne.model';
import { PersonneService } from 'app/entities/personne/service/personne.service';
import { IInfosBancairesHisto } from '../infos-bancaires-histo.model';
import { InfosBancairesHistoService } from '../service/infos-bancaires-histo.service';

import { InfosBancairesHistoFormService } from './infos-bancaires-histo-form.service';
import { InfosBancairesHistoUpdate } from './infos-bancaires-histo-update';

describe('InfosBancairesHisto Management Update Component', () => {
  let comp: InfosBancairesHistoUpdate;
  let fixture: ComponentFixture<InfosBancairesHistoUpdate>;
  let activatedRoute: ActivatedRoute;
  let infosBancairesHistoFormService: InfosBancairesHistoFormService;
  let infosBancairesHistoService: InfosBancairesHistoService;
  let dossierService: DossierService;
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

    fixture = TestBed.createComponent(InfosBancairesHistoUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    infosBancairesHistoFormService = TestBed.inject(InfosBancairesHistoFormService);
    infosBancairesHistoService = TestBed.inject(InfosBancairesHistoService);
    dossierService = TestBed.inject(DossierService);
    personneService = TestBed.inject(PersonneService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const infosBancairesHisto: IInfosBancairesHisto = { id: 12345 };
      const dossier: IDossier = { id: 13043 };
      infosBancairesHisto.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ infosBancairesHisto });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Personne query and add missing value', () => {
      const infosBancairesHisto: IInfosBancairesHisto = { id: 12345 };
      const personne: IPersonne = { id: 31648 };
      infosBancairesHisto.personne = personne;

      const personneCollection: IPersonne[] = [{ id: 31648 }];
      jest.spyOn(personneService, 'query').mockReturnValue(of(new HttpResponse({ body: personneCollection })));
      const additionalPersonnes = [personne];
      const expectedCollection: IPersonne[] = [...additionalPersonnes, ...personneCollection];
      jest.spyOn(personneService, 'addPersonneToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ infosBancairesHisto });
      comp.ngOnInit();

      expect(personneService.query).toHaveBeenCalled();
      expect(personneService.addPersonneToCollectionIfMissing).toHaveBeenCalledWith(
        personneCollection,
        ...additionalPersonnes.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.personnesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const infosBancairesHisto: IInfosBancairesHisto = { id: 12345 };
      const dossier: IDossier = { id: 13043 };
      infosBancairesHisto.dossier = dossier;
      const personne: IPersonne = { id: 31648 };
      infosBancairesHisto.personne = personne;

      activatedRoute.data = of({ infosBancairesHisto });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.personnesSharedCollection()).toContainEqual(personne);
      expect(comp.infosBancairesHisto).toEqual(infosBancairesHisto);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInfosBancairesHisto>>();
      const infosBancairesHisto = { id: 28516 };
      jest.spyOn(infosBancairesHistoFormService, 'getInfosBancairesHisto').mockReturnValue(infosBancairesHisto);
      jest.spyOn(infosBancairesHistoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ infosBancairesHisto });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: infosBancairesHisto }));
      saveSubject.complete();

      // THEN
      expect(infosBancairesHistoFormService.getInfosBancairesHisto).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(infosBancairesHistoService.update).toHaveBeenCalledWith(expect.objectContaining(infosBancairesHisto));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInfosBancairesHisto>>();
      const infosBancairesHisto = { id: 28516 };
      jest.spyOn(infosBancairesHistoFormService, 'getInfosBancairesHisto').mockReturnValue({ id: null });
      jest.spyOn(infosBancairesHistoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ infosBancairesHisto: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: infosBancairesHisto }));
      saveSubject.complete();

      // THEN
      expect(infosBancairesHistoFormService.getInfosBancairesHisto).toHaveBeenCalled();
      expect(infosBancairesHistoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInfosBancairesHisto>>();
      const infosBancairesHisto = { id: 28516 };
      jest.spyOn(infosBancairesHistoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ infosBancairesHisto });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(infosBancairesHistoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareDossier', () => {
      it('should forward to dossierService', () => {
        const entity = { id: 13043 };
        const entity2 = { id: 13501 };
        jest.spyOn(dossierService, 'compareDossier');
        comp.compareDossier(entity, entity2);
        expect(dossierService.compareDossier).toHaveBeenCalledWith(entity, entity2);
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
