import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { StatutDossierService } from '../service/statut-dossier.service';
import { IStatutDossier } from '../statut-dossier.model';

import { StatutDossierFormService } from './statut-dossier-form.service';
import { StatutDossierUpdate } from './statut-dossier-update';

describe('StatutDossier Management Update Component', () => {
  let comp: StatutDossierUpdate;
  let fixture: ComponentFixture<StatutDossierUpdate>;
  let activatedRoute: ActivatedRoute;
  let statutDossierFormService: StatutDossierFormService;
  let statutDossierService: StatutDossierService;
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

    fixture = TestBed.createComponent(StatutDossierUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    statutDossierFormService = TestBed.inject(StatutDossierFormService);
    statutDossierService = TestBed.inject(StatutDossierService);
    dossierService = TestBed.inject(DossierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Dossier query and add missing value', () => {
      const statutDossier: IStatutDossier = { id: 9110 };
      const dossier: IDossier = { id: 13043 };
      statutDossier.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ statutDossier });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const statutDossier: IStatutDossier = { id: 9110 };
      const dossier: IDossier = { id: 13043 };
      statutDossier.dossier = dossier;

      activatedRoute.data = of({ statutDossier });
      comp.ngOnInit();

      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.statutDossier).toEqual(statutDossier);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IStatutDossier>>();
      const statutDossier = { id: 4096 };
      jest.spyOn(statutDossierFormService, 'getStatutDossier').mockReturnValue(statutDossier);
      jest.spyOn(statutDossierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ statutDossier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: statutDossier }));
      saveSubject.complete();

      // THEN
      expect(statutDossierFormService.getStatutDossier).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(statutDossierService.update).toHaveBeenCalledWith(expect.objectContaining(statutDossier));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IStatutDossier>>();
      const statutDossier = { id: 4096 };
      jest.spyOn(statutDossierFormService, 'getStatutDossier').mockReturnValue({ id: null });
      jest.spyOn(statutDossierService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ statutDossier: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: statutDossier }));
      saveSubject.complete();

      // THEN
      expect(statutDossierFormService.getStatutDossier).toHaveBeenCalled();
      expect(statutDossierService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IStatutDossier>>();
      const statutDossier = { id: 4096 };
      jest.spyOn(statutDossierService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ statutDossier });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(statutDossierService.update).toHaveBeenCalled();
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
