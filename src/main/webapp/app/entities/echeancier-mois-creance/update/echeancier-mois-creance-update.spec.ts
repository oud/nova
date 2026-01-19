import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEcheancierMois } from 'app/entities/echeancier-mois/echeancier-mois.model';
import { EcheancierMoisService } from 'app/entities/echeancier-mois/service/echeancier-mois.service';
import { IEcheancierMoisCreance } from '../echeancier-mois-creance.model';
import { EcheancierMoisCreanceService } from '../service/echeancier-mois-creance.service';

import { EcheancierMoisCreanceFormService } from './echeancier-mois-creance-form.service';
import { EcheancierMoisCreanceUpdate } from './echeancier-mois-creance-update';

describe('EcheancierMoisCreance Management Update Component', () => {
  let comp: EcheancierMoisCreanceUpdate;
  let fixture: ComponentFixture<EcheancierMoisCreanceUpdate>;
  let activatedRoute: ActivatedRoute;
  let echeancierMoisCreanceFormService: EcheancierMoisCreanceFormService;
  let echeancierMoisCreanceService: EcheancierMoisCreanceService;
  let echeancierMoisService: EcheancierMoisService;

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

    fixture = TestBed.createComponent(EcheancierMoisCreanceUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    echeancierMoisCreanceFormService = TestBed.inject(EcheancierMoisCreanceFormService);
    echeancierMoisCreanceService = TestBed.inject(EcheancierMoisCreanceService);
    echeancierMoisService = TestBed.inject(EcheancierMoisService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call EcheancierMois query and add missing value', () => {
      const echeancierMoisCreance: IEcheancierMoisCreance = { id: 27406 };
      const echeancierMois: IEcheancierMois = { id: 19935 };
      echeancierMoisCreance.echeancierMois = echeancierMois;

      const echeancierMoisCollection: IEcheancierMois[] = [{ id: 19935 }];
      jest.spyOn(echeancierMoisService, 'query').mockReturnValue(of(new HttpResponse({ body: echeancierMoisCollection })));
      const additionalEcheancierMois = [echeancierMois];
      const expectedCollection: IEcheancierMois[] = [...additionalEcheancierMois, ...echeancierMoisCollection];
      jest.spyOn(echeancierMoisService, 'addEcheancierMoisToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ echeancierMoisCreance });
      comp.ngOnInit();

      expect(echeancierMoisService.query).toHaveBeenCalled();
      expect(echeancierMoisService.addEcheancierMoisToCollectionIfMissing).toHaveBeenCalledWith(
        echeancierMoisCollection,
        ...additionalEcheancierMois.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.echeancierMoisSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const echeancierMoisCreance: IEcheancierMoisCreance = { id: 27406 };
      const echeancierMois: IEcheancierMois = { id: 19935 };
      echeancierMoisCreance.echeancierMois = echeancierMois;

      activatedRoute.data = of({ echeancierMoisCreance });
      comp.ngOnInit();

      expect(comp.echeancierMoisSharedCollection()).toContainEqual(echeancierMois);
      expect(comp.echeancierMoisCreance).toEqual(echeancierMoisCreance);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMoisCreance>>();
      const echeancierMoisCreance = { id: 5082 };
      jest.spyOn(echeancierMoisCreanceFormService, 'getEcheancierMoisCreance').mockReturnValue(echeancierMoisCreance);
      jest.spyOn(echeancierMoisCreanceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMoisCreance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancierMoisCreance }));
      saveSubject.complete();

      // THEN
      expect(echeancierMoisCreanceFormService.getEcheancierMoisCreance).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(echeancierMoisCreanceService.update).toHaveBeenCalledWith(expect.objectContaining(echeancierMoisCreance));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMoisCreance>>();
      const echeancierMoisCreance = { id: 5082 };
      jest.spyOn(echeancierMoisCreanceFormService, 'getEcheancierMoisCreance').mockReturnValue({ id: null });
      jest.spyOn(echeancierMoisCreanceService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMoisCreance: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancierMoisCreance }));
      saveSubject.complete();

      // THEN
      expect(echeancierMoisCreanceFormService.getEcheancierMoisCreance).toHaveBeenCalled();
      expect(echeancierMoisCreanceService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMoisCreance>>();
      const echeancierMoisCreance = { id: 5082 };
      jest.spyOn(echeancierMoisCreanceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMoisCreance });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(echeancierMoisCreanceService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareEcheancierMois', () => {
      it('should forward to echeancierMoisService', () => {
        const entity = { id: 19935 };
        const entity2 = { id: 8138 };
        jest.spyOn(echeancierMoisService, 'compareEcheancierMois');
        comp.compareEcheancierMois(entity, entity2);
        expect(echeancierMoisService.compareEcheancierMois).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
