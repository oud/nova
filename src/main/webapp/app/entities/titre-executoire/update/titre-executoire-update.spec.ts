import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { TitreExecutoireService } from '../service/titre-executoire.service';
import { ITitreExecutoire } from '../titre-executoire.model';

import { TitreExecutoireFormService } from './titre-executoire-form.service';
import { TitreExecutoireUpdate } from './titre-executoire-update';

describe('TitreExecutoire Management Update Component', () => {
  let comp: TitreExecutoireUpdate;
  let fixture: ComponentFixture<TitreExecutoireUpdate>;
  let activatedRoute: ActivatedRoute;
  let titreExecutoireFormService: TitreExecutoireFormService;
  let titreExecutoireService: TitreExecutoireService;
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

    fixture = TestBed.createComponent(TitreExecutoireUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    titreExecutoireFormService = TestBed.inject(TitreExecutoireFormService);
    titreExecutoireService = TestBed.inject(TitreExecutoireService);
    dossierService = TestBed.inject(DossierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const titreExecutoire: ITitreExecutoire = { id: 20057 };
      const dossier: IDossier = { id: 13043 };
      titreExecutoire.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ titreExecutoire });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const titreExecutoire: ITitreExecutoire = { id: 20057 };
      const dossier: IDossier = { id: 13043 };
      titreExecutoire.dossier = dossier;

      activatedRoute.data = of({ titreExecutoire });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.titreExecutoire).toEqual(titreExecutoire);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITitreExecutoire>>();
      const titreExecutoire = { id: 4404 };
      jest.spyOn(titreExecutoireFormService, 'getTitreExecutoire').mockReturnValue(titreExecutoire);
      jest.spyOn(titreExecutoireService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ titreExecutoire });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: titreExecutoire }));
      saveSubject.complete();

      // THEN
      expect(titreExecutoireFormService.getTitreExecutoire).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(titreExecutoireService.update).toHaveBeenCalledWith(expect.objectContaining(titreExecutoire));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITitreExecutoire>>();
      const titreExecutoire = { id: 4404 };
      jest.spyOn(titreExecutoireFormService, 'getTitreExecutoire').mockReturnValue({ id: null });
      jest.spyOn(titreExecutoireService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ titreExecutoire: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: titreExecutoire }));
      saveSubject.complete();

      // THEN
      expect(titreExecutoireFormService.getTitreExecutoire).toHaveBeenCalled();
      expect(titreExecutoireService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITitreExecutoire>>();
      const titreExecutoire = { id: 4404 };
      jest.spyOn(titreExecutoireService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ titreExecutoire });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(titreExecutoireService.update).toHaveBeenCalled();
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
