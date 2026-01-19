import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEtudeSolvabilite } from 'app/entities/etude-solvabilite/etude-solvabilite.model';
import { EtudeSolvabiliteService } from 'app/entities/etude-solvabilite/service/etude-solvabilite.service';
import { IMoisSolvabilite } from '../mois-solvabilite.model';
import { MoisSolvabiliteService } from '../service/mois-solvabilite.service';

import { MoisSolvabiliteFormService } from './mois-solvabilite-form.service';
import { MoisSolvabiliteUpdate } from './mois-solvabilite-update';

describe('MoisSolvabilite Management Update Component', () => {
  let comp: MoisSolvabiliteUpdate;
  let fixture: ComponentFixture<MoisSolvabiliteUpdate>;
  let activatedRoute: ActivatedRoute;
  let moisSolvabiliteFormService: MoisSolvabiliteFormService;
  let moisSolvabiliteService: MoisSolvabiliteService;
  let etudeSolvabiliteService: EtudeSolvabiliteService;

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

    fixture = TestBed.createComponent(MoisSolvabiliteUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    moisSolvabiliteFormService = TestBed.inject(MoisSolvabiliteFormService);
    moisSolvabiliteService = TestBed.inject(MoisSolvabiliteService);
    etudeSolvabiliteService = TestBed.inject(EtudeSolvabiliteService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call EtudeSolvabilite query and add missing value', () => {
      const moisSolvabilite: IMoisSolvabilite = { id: 11898 };
      const etudeSolvabilite: IEtudeSolvabilite = { id: 7235 };
      moisSolvabilite.etudeSolvabilite = etudeSolvabilite;

      const etudeSolvabiliteCollection: IEtudeSolvabilite[] = [{ id: 7235 }];
      jest.spyOn(etudeSolvabiliteService, 'query').mockReturnValue(of(new HttpResponse({ body: etudeSolvabiliteCollection })));
      const additionalEtudeSolvabilites = [etudeSolvabilite];
      const expectedCollection: IEtudeSolvabilite[] = [...additionalEtudeSolvabilites, ...etudeSolvabiliteCollection];
      jest.spyOn(etudeSolvabiliteService, 'addEtudeSolvabiliteToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ moisSolvabilite });
      comp.ngOnInit();

      expect(etudeSolvabiliteService.query).toHaveBeenCalled();
      expect(etudeSolvabiliteService.addEtudeSolvabiliteToCollectionIfMissing).toHaveBeenCalledWith(
        etudeSolvabiliteCollection,
        ...additionalEtudeSolvabilites.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.etudeSolvabilitesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const moisSolvabilite: IMoisSolvabilite = { id: 11898 };
      const etudeSolvabilite: IEtudeSolvabilite = { id: 7235 };
      moisSolvabilite.etudeSolvabilite = etudeSolvabilite;

      activatedRoute.data = of({ moisSolvabilite });
      comp.ngOnInit();

      expect(comp.etudeSolvabilitesSharedCollection()).toContainEqual(etudeSolvabilite);
      expect(comp.moisSolvabilite).toEqual(moisSolvabilite);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMoisSolvabilite>>();
      const moisSolvabilite = { id: 21001 };
      jest.spyOn(moisSolvabiliteFormService, 'getMoisSolvabilite').mockReturnValue(moisSolvabilite);
      jest.spyOn(moisSolvabiliteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ moisSolvabilite });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: moisSolvabilite }));
      saveSubject.complete();

      // THEN
      expect(moisSolvabiliteFormService.getMoisSolvabilite).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(moisSolvabiliteService.update).toHaveBeenCalledWith(expect.objectContaining(moisSolvabilite));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMoisSolvabilite>>();
      const moisSolvabilite = { id: 21001 };
      jest.spyOn(moisSolvabiliteFormService, 'getMoisSolvabilite').mockReturnValue({ id: null });
      jest.spyOn(moisSolvabiliteService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ moisSolvabilite: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: moisSolvabilite }));
      saveSubject.complete();

      // THEN
      expect(moisSolvabiliteFormService.getMoisSolvabilite).toHaveBeenCalled();
      expect(moisSolvabiliteService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMoisSolvabilite>>();
      const moisSolvabilite = { id: 21001 };
      jest.spyOn(moisSolvabiliteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ moisSolvabilite });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(moisSolvabiliteService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareEtudeSolvabilite', () => {
      it('should forward to etudeSolvabiliteService', () => {
        const entity = { id: 7235 };
        const entity2 = { id: 30334 };
        jest.spyOn(etudeSolvabiliteService, 'compareEtudeSolvabilite');
        comp.compareEtudeSolvabilite(entity, entity2);
        expect(etudeSolvabiliteService.compareEtudeSolvabilite).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
