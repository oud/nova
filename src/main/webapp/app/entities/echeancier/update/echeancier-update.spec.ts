import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEtudeSolvabilite } from 'app/entities/etude-solvabilite/etude-solvabilite.model';
import { EtudeSolvabiliteService } from 'app/entities/etude-solvabilite/service/etude-solvabilite.service';
import { IPenalite } from 'app/entities/penalite/penalite.model';
import { PenaliteService } from 'app/entities/penalite/service/penalite.service';
import { IProcedure } from 'app/entities/procedure/procedure.model';
import { ProcedureService } from 'app/entities/procedure/service/procedure.service';
import { IEcheancier } from '../echeancier.model';
import { EcheancierService } from '../service/echeancier.service';

import { EcheancierFormService } from './echeancier-form.service';
import { EcheancierUpdate } from './echeancier-update';

describe('Echeancier Management Update Component', () => {
  let comp: EcheancierUpdate;
  let fixture: ComponentFixture<EcheancierUpdate>;
  let activatedRoute: ActivatedRoute;
  let echeancierFormService: EcheancierFormService;
  let echeancierService: EcheancierService;
  let penaliteService: PenaliteService;
  let etudeSolvabiliteService: EtudeSolvabiliteService;
  let procedureService: ProcedureService;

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

    fixture = TestBed.createComponent(EcheancierUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    echeancierFormService = TestBed.inject(EcheancierFormService);
    echeancierService = TestBed.inject(EcheancierService);
    penaliteService = TestBed.inject(PenaliteService);
    etudeSolvabiliteService = TestBed.inject(EtudeSolvabiliteService);
    procedureService = TestBed.inject(ProcedureService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Penalite query and add missing value', () => {
      const echeancier: IEcheancier = { id: 2459 };
      const penalite: IPenalite = { id: 30588 };
      echeancier.penalite = penalite;

      const penaliteCollection: IPenalite[] = [{ id: 30588 }];
      jest.spyOn(penaliteService, 'query').mockReturnValue(of(new HttpResponse({ body: penaliteCollection })));
      const additionalPenalites = [penalite];
      const expectedCollection: IPenalite[] = [...additionalPenalites, ...penaliteCollection];
      jest.spyOn(penaliteService, 'addPenaliteToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ echeancier });
      comp.ngOnInit();

      expect(penaliteService.query).toHaveBeenCalled();
      expect(penaliteService.addPenaliteToCollectionIfMissing).toHaveBeenCalledWith(
        penaliteCollection,
        ...additionalPenalites.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.penalitesSharedCollection()).toEqual(expectedCollection);
    });

    it('should call EtudeSolvabilite query and add missing value', () => {
      const echeancier: IEcheancier = { id: 2459 };
      const etude: IEtudeSolvabilite = { id: 7235 };
      echeancier.etude = etude;

      const etudeSolvabiliteCollection: IEtudeSolvabilite[] = [{ id: 7235 }];
      jest.spyOn(etudeSolvabiliteService, 'query').mockReturnValue(of(new HttpResponse({ body: etudeSolvabiliteCollection })));
      const additionalEtudeSolvabilites = [etude];
      const expectedCollection: IEtudeSolvabilite[] = [...additionalEtudeSolvabilites, ...etudeSolvabiliteCollection];
      jest.spyOn(etudeSolvabiliteService, 'addEtudeSolvabiliteToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ echeancier });
      comp.ngOnInit();

      expect(etudeSolvabiliteService.query).toHaveBeenCalled();
      expect(etudeSolvabiliteService.addEtudeSolvabiliteToCollectionIfMissing).toHaveBeenCalledWith(
        etudeSolvabiliteCollection,
        ...additionalEtudeSolvabilites.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.etudeSolvabilitesSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Procedure query and add missing value', () => {
      const echeancier: IEcheancier = { id: 2459 };
      const procedure: IProcedure = { id: 18719 };
      echeancier.procedure = procedure;

      const procedureCollection: IProcedure[] = [{ id: 18719 }];
      jest.spyOn(procedureService, 'query').mockReturnValue(of(new HttpResponse({ body: procedureCollection })));
      const additionalProcedures = [procedure];
      const expectedCollection: IProcedure[] = [...additionalProcedures, ...procedureCollection];
      jest.spyOn(procedureService, 'addProcedureToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ echeancier });
      comp.ngOnInit();

      expect(procedureService.query).toHaveBeenCalled();
      expect(procedureService.addProcedureToCollectionIfMissing).toHaveBeenCalledWith(
        procedureCollection,
        ...additionalProcedures.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.proceduresSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const echeancier: IEcheancier = { id: 2459 };
      const penalite: IPenalite = { id: 30588 };
      echeancier.penalite = penalite;
      const etude: IEtudeSolvabilite = { id: 7235 };
      echeancier.etude = etude;
      const procedure: IProcedure = { id: 18719 };
      echeancier.procedure = procedure;

      activatedRoute.data = of({ echeancier });
      comp.ngOnInit();

      expect(comp.penalitesSharedCollection()).toContainEqual(penalite);
      expect(comp.etudeSolvabilitesSharedCollection()).toContainEqual(etude);
      expect(comp.proceduresSharedCollection()).toContainEqual(procedure);
      expect(comp.echeancier).toEqual(echeancier);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancier>>();
      const echeancier = { id: 15343 };
      jest.spyOn(echeancierFormService, 'getEcheancier').mockReturnValue(echeancier);
      jest.spyOn(echeancierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancier }));
      saveSubject.complete();

      // THEN
      expect(echeancierFormService.getEcheancier).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(echeancierService.update).toHaveBeenCalledWith(expect.objectContaining(echeancier));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancier>>();
      const echeancier = { id: 15343 };
      jest.spyOn(echeancierFormService, 'getEcheancier').mockReturnValue({ id: null });
      jest.spyOn(echeancierService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancier: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancier }));
      saveSubject.complete();

      // THEN
      expect(echeancierFormService.getEcheancier).toHaveBeenCalled();
      expect(echeancierService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancier>>();
      const echeancier = { id: 15343 };
      jest.spyOn(echeancierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(echeancierService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('comparePenalite', () => {
      it('should forward to penaliteService', () => {
        const entity = { id: 30588 };
        const entity2 = { id: 12058 };
        jest.spyOn(penaliteService, 'comparePenalite');
        comp.comparePenalite(entity, entity2);
        expect(penaliteService.comparePenalite).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareEtudeSolvabilite', () => {
      it('should forward to etudeSolvabiliteService', () => {
        const entity = { id: 7235 };
        const entity2 = { id: 30334 };
        jest.spyOn(etudeSolvabiliteService, 'compareEtudeSolvabilite');
        comp.compareEtudeSolvabilite(entity, entity2);
        expect(etudeSolvabiliteService.compareEtudeSolvabilite).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareProcedure', () => {
      it('should forward to procedureService', () => {
        const entity = { id: 18719 };
        const entity2 = { id: 7490 };
        jest.spyOn(procedureService, 'compareProcedure');
        comp.compareProcedure(entity, entity2);
        expect(procedureService.compareProcedure).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
