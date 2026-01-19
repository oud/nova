import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDemarche } from 'app/entities/demarche/demarche.model';
import { DemarcheService } from 'app/entities/demarche/service/demarche.service';
import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IHistoriqueAction } from '../historique-action.model';
import { HistoriqueActionService } from '../service/historique-action.service';

import { HistoriqueActionFormService } from './historique-action-form.service';
import { HistoriqueActionUpdate } from './historique-action-update';

describe('HistoriqueAction Management Update Component', () => {
  let comp: HistoriqueActionUpdate;
  let fixture: ComponentFixture<HistoriqueActionUpdate>;
  let activatedRoute: ActivatedRoute;
  let historiqueActionFormService: HistoriqueActionFormService;
  let historiqueActionService: HistoriqueActionService;
  let dossierService: DossierService;
  let demarcheService: DemarcheService;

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

    fixture = TestBed.createComponent(HistoriqueActionUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    historiqueActionFormService = TestBed.inject(HistoriqueActionFormService);
    historiqueActionService = TestBed.inject(HistoriqueActionService);
    dossierService = TestBed.inject(DossierService);
    demarcheService = TestBed.inject(DemarcheService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const historiqueAction: IHistoriqueAction = { id: 10985 };
      const dossier: IDossier = { id: 13043 };
      historiqueAction.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ historiqueAction });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Demarche query and add missing value', () => {
      const historiqueAction: IHistoriqueAction = { id: 10985 };
      const demarche: IDemarche = { id: 7199 };
      historiqueAction.demarche = demarche;

      const demarcheCollection: IDemarche[] = [{ id: 7199 }];
      jest.spyOn(demarcheService, 'query').mockReturnValue(of(new HttpResponse({ body: demarcheCollection })));
      const additionalDemarches = [demarche];
      const expectedCollection: IDemarche[] = [...additionalDemarches, ...demarcheCollection];
      jest.spyOn(demarcheService, 'addDemarcheToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ historiqueAction });
      comp.ngOnInit();

      expect(demarcheService.query).toHaveBeenCalled();
      expect(demarcheService.addDemarcheToCollectionIfMissing).toHaveBeenCalledWith(
        demarcheCollection,
        ...additionalDemarches.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.demarchesSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const historiqueAction: IHistoriqueAction = { id: 10985 };
      const dossier: IDossier = { id: 13043 };
      historiqueAction.dossier = dossier;
      const demarche: IDemarche = { id: 7199 };
      historiqueAction.demarche = demarche;

      activatedRoute.data = of({ historiqueAction });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.demarchesSharedCollection()).toContainEqual(demarche);
      expect(comp.historiqueAction).toEqual(historiqueAction);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IHistoriqueAction>>();
      const historiqueAction = { id: 7263 };
      jest.spyOn(historiqueActionFormService, 'getHistoriqueAction').mockReturnValue(historiqueAction);
      jest.spyOn(historiqueActionService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ historiqueAction });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: historiqueAction }));
      saveSubject.complete();

      // THEN
      expect(historiqueActionFormService.getHistoriqueAction).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(historiqueActionService.update).toHaveBeenCalledWith(expect.objectContaining(historiqueAction));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IHistoriqueAction>>();
      const historiqueAction = { id: 7263 };
      jest.spyOn(historiqueActionFormService, 'getHistoriqueAction').mockReturnValue({ id: null });
      jest.spyOn(historiqueActionService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ historiqueAction: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: historiqueAction }));
      saveSubject.complete();

      // THEN
      expect(historiqueActionFormService.getHistoriqueAction).toHaveBeenCalled();
      expect(historiqueActionService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IHistoriqueAction>>();
      const historiqueAction = { id: 7263 };
      jest.spyOn(historiqueActionService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ historiqueAction });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(historiqueActionService.update).toHaveBeenCalled();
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

    describe('compareDemarche', () => {
      it('should forward to demarcheService', () => {
        const entity = { id: 7199 };
        const entity2 = { id: 10476 };
        jest.spyOn(demarcheService, 'compareDemarche');
        comp.compareDemarche(entity, entity2);
        expect(demarcheService.compareDemarche).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
