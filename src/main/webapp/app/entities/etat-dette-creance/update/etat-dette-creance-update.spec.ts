import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { EcheancierService } from 'app/entities/echeancier/service/echeancier.service';
import { IEtatDetteCreance } from '../etat-dette-creance.model';
import { EtatDetteCreanceService } from '../service/etat-dette-creance.service';

import { EtatDetteCreanceFormService } from './etat-dette-creance-form.service';
import { EtatDetteCreanceUpdate } from './etat-dette-creance-update';

describe('EtatDetteCreance Management Update Component', () => {
  let comp: EtatDetteCreanceUpdate;
  let fixture: ComponentFixture<EtatDetteCreanceUpdate>;
  let activatedRoute: ActivatedRoute;
  let etatDetteCreanceFormService: EtatDetteCreanceFormService;
  let etatDetteCreanceService: EtatDetteCreanceService;
  let echeancierService: EcheancierService;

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

    fixture = TestBed.createComponent(EtatDetteCreanceUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    etatDetteCreanceFormService = TestBed.inject(EtatDetteCreanceFormService);
    etatDetteCreanceService = TestBed.inject(EtatDetteCreanceService);
    echeancierService = TestBed.inject(EcheancierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Echeancier query and add missing value', () => {
      const etatDetteCreance: IEtatDetteCreance = { id: 18117 };
      const echeancier: IEcheancier = { id: 15343 };
      etatDetteCreance.echeancier = echeancier;

      const echeancierCollection: IEcheancier[] = [{ id: 15343 }];
      jest.spyOn(echeancierService, 'query').mockReturnValue(of(new HttpResponse({ body: echeancierCollection })));
      const additionalEcheanciers = [echeancier];
      const expectedCollection: IEcheancier[] = [...additionalEcheanciers, ...echeancierCollection];
      jest.spyOn(echeancierService, 'addEcheancierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ etatDetteCreance });
      comp.ngOnInit();

      expect(echeancierService.query).toHaveBeenCalled();
      expect(echeancierService.addEcheancierToCollectionIfMissing).toHaveBeenCalledWith(
        echeancierCollection,
        ...additionalEcheanciers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.echeanciersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const etatDetteCreance: IEtatDetteCreance = { id: 18117 };
      const echeancier: IEcheancier = { id: 15343 };
      etatDetteCreance.echeancier = echeancier;

      activatedRoute.data = of({ etatDetteCreance });
      comp.ngOnInit();

      expect(comp.echeanciersSharedCollection()).toContainEqual(echeancier);
      expect(comp.etatDetteCreance).toEqual(etatDetteCreance);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtatDetteCreance>>();
      const etatDetteCreance = { id: 13430 };
      jest.spyOn(etatDetteCreanceFormService, 'getEtatDetteCreance').mockReturnValue(etatDetteCreance);
      jest.spyOn(etatDetteCreanceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etatDetteCreance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: etatDetteCreance }));
      saveSubject.complete();

      // THEN
      expect(etatDetteCreanceFormService.getEtatDetteCreance).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(etatDetteCreanceService.update).toHaveBeenCalledWith(expect.objectContaining(etatDetteCreance));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtatDetteCreance>>();
      const etatDetteCreance = { id: 13430 };
      jest.spyOn(etatDetteCreanceFormService, 'getEtatDetteCreance').mockReturnValue({ id: null });
      jest.spyOn(etatDetteCreanceService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etatDetteCreance: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: etatDetteCreance }));
      saveSubject.complete();

      // THEN
      expect(etatDetteCreanceFormService.getEtatDetteCreance).toHaveBeenCalled();
      expect(etatDetteCreanceService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEtatDetteCreance>>();
      const etatDetteCreance = { id: 13430 };
      jest.spyOn(etatDetteCreanceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ etatDetteCreance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(etatDetteCreanceService.update).toHaveBeenCalled();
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
  });
});
