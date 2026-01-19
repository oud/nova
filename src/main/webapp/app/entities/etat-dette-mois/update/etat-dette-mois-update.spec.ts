import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IDossier } from 'app/entities/dossier/dossier.model';
import { DossierService } from 'app/entities/dossier/service/dossier.service';
import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { EcheancierService } from 'app/entities/echeancier/service/echeancier.service';
import { IEtatDetteMois } from '../etat-dette-mois.model';
import { EtatDetteMoisService } from '../service/etat-dette-mois.service';

import { EtatDetteMoisFormService } from './etat-dette-mois-form.service';
import { EtatDetteMoisUpdate } from './etat-dette-mois-update';

describe('EtatDetteMois Management Update Component', () => {
  let comp: EtatDetteMoisUpdate;
  let fixture: ComponentFixture<EtatDetteMoisUpdate>;
  let activatedRoute: ActivatedRoute;
  let etatDetteMoisFormService: EtatDetteMoisFormService;
  let etatDetteMoisService: EtatDetteMoisService;
  let echeancierService: EcheancierService;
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

    fixture = TestBed.createComponent(EtatDetteMoisUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    etatDetteMoisFormService = TestBed.inject(EtatDetteMoisFormService);
    etatDetteMoisService = TestBed.inject(EtatDetteMoisService);
    echeancierService = TestBed.inject(EcheancierService);
    dossierService = TestBed.inject(DossierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Echeancier query and add missing value', () => {
      const etatDetteMois: IEtatDetteMois = { id: 4137 };
      const echeancier: IEcheancier = { id: 15343 };
      etatDetteMois.echeancier = echeancier;

      const echeancierCollection: IEcheancier[] = [{ id: 15343 }];
      jest.spyOn(echeancierService, 'query').mockReturnValue(of(new HttpResponse({ body: echeancierCollection })));
      const additionalEcheanciers = [echeancier];
      const expectedCollection: IEcheancier[] = [...additionalEcheanciers, ...echeancierCollection];
      jest.spyOn(echeancierService, 'addEcheancierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ etatDetteMois });
      comp.ngOnInit();

      expect(echeancierService.query).toHaveBeenCalled();
      expect(echeancierService.addEcheancierToCollectionIfMissing).toHaveBeenCalledWith(
        echeancierCollection,
        ...additionalEcheanciers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.echeanciersSharedCollection()).toEqual(expectedCollection);
    });

    it('should call Dossier query and add missing value', () => {
      const etatDetteMois: IEtatDetteMois = { id: 4137 };
      const dossier: IDossier = { id: 13043 };
      etatDetteMois.dossier = dossier;

      const dossierCollection: IDossier[] = [{ id: 13043 }];
      jest.spyOn(dossierService, 'query').mockReturnValue(of(new HttpResponse({ body: dossierCollection })));
      const additionalDossiers = [dossier];
      const expectedCollection: IDossier[] = [...additionalDossiers, ...dossierCollection];
      jest.spyOn(dossierService, 'addDossierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ etatDetteMois });
      comp.ngOnInit();

      expect(dossierService.query).toHaveBeenCalled();
      expect(dossierService.addDossierToCollectionIfMissing).toHaveBeenCalledWith(
        dossierCollection,
        ...additionalDossiers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.dossiersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const etatDetteMois: IEtatDetteMois = { id: 4137 };
      const echeancier: IEcheancier = { id: 15343 };
      etatDetteMois.echeancier = echeancier;
      const dossier: IDossier = { id: 13043 };
      etatDetteMois.dossier = dossier;

      activatedRoute.data = of({ etatDetteMois });
      comp.ngOnInit();

      expect(comp.echeanciersSharedCollection()).toContainEqual(echeancier);
      expect(comp.dossiersSharedCollection()).toContainEqual(dossier);
      expect(comp.etatDetteMois).toEqual(etatDetteMois);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtatDetteMois>>();
      const etatDetteMois = { id: 1728 };
      jest.spyOn(etatDetteMoisFormService, 'getEtatDetteMois').mockReturnValue(etatDetteMois);
      jest.spyOn(etatDetteMoisService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etatDetteMois });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: etatDetteMois }));
      saveSubject.complete();

      // THEN
      expect(etatDetteMoisFormService.getEtatDetteMois).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(etatDetteMoisService.update).toHaveBeenCalledWith(expect.objectContaining(etatDetteMois));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtatDetteMois>>();
      const etatDetteMois = { id: 1728 };
      jest.spyOn(etatDetteMoisFormService, 'getEtatDetteMois').mockReturnValue({ id: null });
      jest.spyOn(etatDetteMoisService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etatDetteMois: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: etatDetteMois }));
      saveSubject.complete();

      // THEN
      expect(etatDetteMoisFormService.getEtatDetteMois).toHaveBeenCalled();
      expect(etatDetteMoisService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtatDetteMois>>();
      const etatDetteMois = { id: 1728 };
      jest.spyOn(etatDetteMoisService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etatDetteMois });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(etatDetteMoisService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareEcheancier', () => {
      it('should forward to echeancierService', () => {
        const entity = { id: 15343 };
        const entity2 = { id: 2459 };
        jest.spyOn(echeancierService, 'compareEcheancier');
        comp.compareEcheancier(entity, entity2);
        expect(echeancierService.compareEcheancier).toHaveBeenCalledWith(entity, entity2);
      });
    });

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
