import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IPenalite } from '../penalite.model';
import { PenaliteService } from '../service/penalite.service';

import { PenaliteFormService } from './penalite-form.service';
import { PenaliteUpdate } from './penalite-update';

describe('Penalite Management Update Component', () => {
  let comp: PenaliteUpdate;
  let fixture: ComponentFixture<PenaliteUpdate>;
  let activatedRoute: ActivatedRoute;
  let penaliteFormService: PenaliteFormService;
  let penaliteService: PenaliteService;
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

    fixture = TestBed.createComponent(PenaliteUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    penaliteFormService = TestBed.inject(PenaliteFormService);
    penaliteService = TestBed.inject(PenaliteService);
    dossierService = TestBed.inject(DossierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const penalite: IPenalite = { id: 12058 };
      const dossier: IDossier = { id: 13043 };
      penalite.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ penalite });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const penalite: IPenalite = { id: 12058 };
      const dossier: IDossier = { id: 13043 };
      penalite.dossier = dossier;

      activatedRoute.data = of({ penalite });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.penalite).toEqual(penalite);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPenalite>>();
      const penalite = { id: 30588 };
      jest.spyOn(penaliteFormService, 'getPenalite').mockReturnValue(penalite);
      jest.spyOn(penaliteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ penalite });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: penalite }));
      saveSubject.complete();

      // THEN
      expect(penaliteFormService.getPenalite).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(penaliteService.update).toHaveBeenCalledWith(expect.objectContaining(penalite));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPenalite>>();
      const penalite = { id: 30588 };
      jest.spyOn(penaliteFormService, 'getPenalite').mockReturnValue({ id: null });
      jest.spyOn(penaliteService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ penalite: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: penalite }));
      saveSubject.complete();

      // THEN
      expect(penaliteFormService.getPenalite).toHaveBeenCalled();
      expect(penaliteService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPenalite>>();
      const penalite = { id: 30588 };
      jest.spyOn(penaliteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ penalite });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(penaliteService.update).toHaveBeenCalled();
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
