import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IProcedure } from 'app/entities/procedure/procedure.model';
import { ProcedureService } from 'app/entities/procedure/service/procedure.service';
import { IModePaiement } from '../mode-paiement.model';
import { ModePaiementService } from '../service/mode-paiement.service';

import { ModePaiementFormService } from './mode-paiement-form.service';
import { ModePaiementUpdate } from './mode-paiement-update';

describe('ModePaiement Management Update Component', () => {
  let comp: ModePaiementUpdate;
  let fixture: ComponentFixture<ModePaiementUpdate>;
  let activatedRoute: ActivatedRoute;
  let modePaiementFormService: ModePaiementFormService;
  let modePaiementService: ModePaiementService;
  let dossierService: DossierService;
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

    fixture = TestBed.createComponent(ModePaiementUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    modePaiementFormService = TestBed.inject(ModePaiementFormService);
    modePaiementService = TestBed.inject(ModePaiementService);
    dossierService = TestBed.inject(DossierService);
    procedureService = TestBed.inject(ProcedureService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const modePaiement: IModePaiement = { id: 32260 };
      const dossier: IDossier = { id: 13043 };
      modePaiement.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ modePaiement });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Procedure query and add missing value', () => {
      const modePaiement: IModePaiement = { id: 32260 };
      const procedure: IProcedure = { id: 18719 };
      modePaiement.procedure = procedure;

      const procedureCollection: IProcedure[] = [{ id: 18719 }];
      jest.spyOn(procedureService, 'query').mockReturnValue(of(new HttpResponse({ body: procedureCollection })));
      const additionalProcedures = [procedure];
      const expectedCollection: IProcedure[] = [...additionalProcedures, ...procedureCollection];
      jest.spyOn(procedureService, 'addProcedureToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ modePaiement });
      comp.ngOnInit();

      expect(procedureService.query).toHaveBeenCalled();
      expect(procedureService.addProcedureToCollectionIfMissing).toHaveBeenCalledWith(
        procedureCollection,
        ...additionalProcedures.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.proceduresSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const modePaiement: IModePaiement = { id: 32260 };
      const dossier: IDossier = { id: 13043 };
      modePaiement.dossier = dossier;
      const procedure: IProcedure = { id: 18719 };
      modePaiement.procedure = procedure;

      activatedRoute.data = of({ modePaiement });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.proceduresSharedCollection()).toContainEqual(procedure);
      expect(comp.modePaiement).toEqual(modePaiement);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IModePaiement>>();
      const modePaiement = { id: 18358 };
      jest.spyOn(modePaiementFormService, 'getModePaiement').mockReturnValue(modePaiement);
      jest.spyOn(modePaiementService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ modePaiement });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: modePaiement }));
      saveSubject.complete();

      // THEN
      expect(modePaiementFormService.getModePaiement).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(modePaiementService.update).toHaveBeenCalledWith(expect.objectContaining(modePaiement));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IModePaiement>>();
      const modePaiement = { id: 18358 };
      jest.spyOn(modePaiementFormService, 'getModePaiement').mockReturnValue({ id: null });
      jest.spyOn(modePaiementService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ modePaiement: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: modePaiement }));
      saveSubject.complete();

      // THEN
      expect(modePaiementFormService.getModePaiement).toHaveBeenCalled();
      expect(modePaiementService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IModePaiement>>();
      const modePaiement = { id: 18358 };
      jest.spyOn(modePaiementService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ modePaiement });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(modePaiementService.update).toHaveBeenCalled();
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
