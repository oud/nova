import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IEtudeSolvabilite } from '../etude-solvabilite.model';
import { EtudeSolvabiliteService } from '../service/etude-solvabilite.service';

import { EtudeSolvabiliteFormService } from './etude-solvabilite-form.service';
import { EtudeSolvabiliteUpdate } from './etude-solvabilite-update';

describe('EtudeSolvabilite Management Update Component', () => {
  let comp: EtudeSolvabiliteUpdate;
  let fixture: ComponentFixture<EtudeSolvabiliteUpdate>;
  let activatedRoute: ActivatedRoute;
  let etudeSolvabiliteFormService: EtudeSolvabiliteFormService;
  let etudeSolvabiliteService: EtudeSolvabiliteService;
  let dossierService: DossierService;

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

    fixture = TestBed.createComponent(EtudeSolvabiliteUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    etudeSolvabiliteFormService = TestBed.inject(EtudeSolvabiliteFormService);
    etudeSolvabiliteService = TestBed.inject(EtudeSolvabiliteService);
    dossierService = TestBed.inject(DossierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const etudeSolvabilite: IEtudeSolvabilite = { id: 30334 };
      const dossier: IDossier = { id: 13043 };
      etudeSolvabilite.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ etudeSolvabilite });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const etudeSolvabilite: IEtudeSolvabilite = { id: 30334 };
      const dossier: IDossier = { id: 13043 };
      etudeSolvabilite.dossier = dossier;

      activatedRoute.data = of({ etudeSolvabilite });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.etudeSolvabilite).toEqual(etudeSolvabilite);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtudeSolvabilite>>();
      const etudeSolvabilite = { id: 7235 };
      jest.spyOn(etudeSolvabiliteFormService, 'getEtudeSolvabilite').mockReturnValue(etudeSolvabilite);
      jest.spyOn(etudeSolvabiliteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etudeSolvabilite });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: etudeSolvabilite }));
      saveSubject.complete();

      // THEN
      expect(etudeSolvabiliteFormService.getEtudeSolvabilite).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(etudeSolvabiliteService.update).toHaveBeenCalledWith(expect.objectContaining(etudeSolvabilite));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtudeSolvabilite>>();
      const etudeSolvabilite = { id: 7235 };
      jest.spyOn(etudeSolvabiliteFormService, 'getEtudeSolvabilite').mockReturnValue({ id: null });
      jest.spyOn(etudeSolvabiliteService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etudeSolvabilite: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: etudeSolvabilite }));
      saveSubject.complete();

      // THEN
      expect(etudeSolvabiliteFormService.getEtudeSolvabilite).toHaveBeenCalled();
      expect(etudeSolvabiliteService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtudeSolvabilite>>();
      const etudeSolvabilite = { id: 7235 };
      jest.spyOn(etudeSolvabiliteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etudeSolvabilite });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(etudeSolvabiliteService.update).toHaveBeenCalled();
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
  });
});
