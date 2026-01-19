import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IProcedure } from 'app/entities/procedure/procedure.model';
import { ProcedureService } from 'app/entities/procedure/service/procedure.service';
import { StatutProcedureService } from '../service/statut-procedure.service';
import { IStatutProcedure } from '../statut-procedure.model';

import { StatutProcedureFormService } from './statut-procedure-form.service';
import { StatutProcedureUpdate } from './statut-procedure-update';

describe('StatutProcedure Management Update Component', () => {
  let comp: StatutProcedureUpdate;
  let fixture: ComponentFixture<StatutProcedureUpdate>;
  let activatedRoute: ActivatedRoute;
  let statutProcedureFormService: StatutProcedureFormService;
  let statutProcedureService: StatutProcedureService;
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

    fixture = TestBed.createComponent(StatutProcedureUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    statutProcedureFormService = TestBed.inject(StatutProcedureFormService);
    statutProcedureService = TestBed.inject(StatutProcedureService);
    procedureService = TestBed.inject(ProcedureService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Procedure query and add missing value', () => {
      const statutProcedure: IStatutProcedure = { id: 5057 };
      const procedure: IProcedure = { id: 18719 };
      statutProcedure.procedure = procedure;

      const procedureCollection: IProcedure[] = [{ id: 18719 }];
      jest.spyOn(procedureService, 'query').mockReturnValue(of(new HttpResponse({ body: procedureCollection })));
      const additionalProcedures = [procedure];
      const expectedCollection: IProcedure[] = [...additionalProcedures, ...procedureCollection];
      jest.spyOn(procedureService, 'addProcedureToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ statutProcedure });
      comp.ngOnInit();

      expect(procedureService.query).toHaveBeenCalled();
      expect(procedureService.addProcedureToCollectionIfMissing).toHaveBeenCalledWith(
        procedureCollection,
        ...additionalProcedures.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.proceduresSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const statutProcedure: IStatutProcedure = { id: 5057 };
      const procedure: IProcedure = { id: 18719 };
      statutProcedure.procedure = procedure;

      activatedRoute.data = of({ statutProcedure });
      comp.ngOnInit();

      expect(comp.proceduresSharedCollection()).toContainEqual(procedure);
      expect(comp.statutProcedure).toEqual(statutProcedure);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IStatutProcedure>>();
      const statutProcedure = { id: 1459 };
      jest.spyOn(statutProcedureFormService, 'getStatutProcedure').mockReturnValue(statutProcedure);
      jest.spyOn(statutProcedureService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ statutProcedure });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: statutProcedure }));
      saveSubject.complete();

      // THEN
      expect(statutProcedureFormService.getStatutProcedure).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(statutProcedureService.update).toHaveBeenCalledWith(expect.objectContaining(statutProcedure));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IStatutProcedure>>();
      const statutProcedure = { id: 1459 };
      jest.spyOn(statutProcedureFormService, 'getStatutProcedure').mockReturnValue({ id: null });
      jest.spyOn(statutProcedureService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ statutProcedure: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: statutProcedure }));
      saveSubject.complete();

      // THEN
      expect(statutProcedureFormService.getStatutProcedure).toHaveBeenCalled();
      expect(statutProcedureService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IStatutProcedure>>();
      const statutProcedure = { id: 1459 };
      jest.spyOn(statutProcedureService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ statutProcedure });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(statutProcedureService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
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
