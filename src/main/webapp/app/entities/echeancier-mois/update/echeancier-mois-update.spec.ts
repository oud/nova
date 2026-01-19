import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEcheancier } from 'app/entities/echeancier/echeancier.model';
import { EcheancierService } from 'app/entities/echeancier/service/echeancier.service';
import { IEcheancierMois } from '../echeancier-mois.model';
import { EcheancierMoisService } from '../service/echeancier-mois.service';

import { EcheancierMoisFormService } from './echeancier-mois-form.service';
import { EcheancierMoisUpdate } from './echeancier-mois-update';

describe('EcheancierMois Management Update Component', () => {
  let comp: EcheancierMoisUpdate;
  let fixture: ComponentFixture<EcheancierMoisUpdate>;
  let activatedRoute: ActivatedRoute;
  let echeancierMoisFormService: EcheancierMoisFormService;
  let echeancierMoisService: EcheancierMoisService;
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

    fixture = TestBed.createComponent(EcheancierMoisUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    echeancierMoisFormService = TestBed.inject(EcheancierMoisFormService);
    echeancierMoisService = TestBed.inject(EcheancierMoisService);
    echeancierService = TestBed.inject(EcheancierService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Echeancier query and add missing value', () => {
      const echeancierMois: IEcheancierMois = { id: 8138 };
      const echeancier: IEcheancier = { id: 15343 };
      echeancierMois.echeancier = echeancier;

      const echeancierCollection: IEcheancier[] = [{ id: 15343 }];
      jest.spyOn(echeancierService, 'query').mockReturnValue(of(new HttpResponse({ body: echeancierCollection })));
      const additionalEcheanciers = [echeancier];
      const expectedCollection: IEcheancier[] = [...additionalEcheanciers, ...echeancierCollection];
      jest.spyOn(echeancierService, 'addEcheancierToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ echeancierMois });
      comp.ngOnInit();

      expect(echeancierService.query).toHaveBeenCalled();
      expect(echeancierService.addEcheancierToCollectionIfMissing).toHaveBeenCalledWith(
        echeancierCollection,
        ...additionalEcheanciers.map(i => expect.objectContaining(i) as typeof i),
      );
      expect(comp.echeanciersSharedCollection()).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const echeancierMois: IEcheancierMois = { id: 8138 };
      const echeancier: IEcheancier = { id: 15343 };
      echeancierMois.echeancier = echeancier;

      activatedRoute.data = of({ echeancierMois });
      comp.ngOnInit();

      expect(comp.echeanciersSharedCollection()).toContainEqual(echeancier);
      expect(comp.echeancierMois).toEqual(echeancierMois);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMois>>();
      const echeancierMois = { id: 19935 };
      jest.spyOn(echeancierMoisFormService, 'getEcheancierMois').mockReturnValue(echeancierMois);
      jest.spyOn(echeancierMoisService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMois });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancierMois }));
      saveSubject.complete();

      // THEN
      expect(echeancierMoisFormService.getEcheancierMois).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(echeancierMoisService.update).toHaveBeenCalledWith(expect.objectContaining(echeancierMois));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMois>>();
      const echeancierMois = { id: 19935 };
      jest.spyOn(echeancierMoisFormService, 'getEcheancierMois').mockReturnValue({ id: null });
      jest.spyOn(echeancierMoisService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMois: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancierMois }));
      saveSubject.complete();

      // THEN
      expect(echeancierMoisFormService.getEcheancierMois).toHaveBeenCalled();
      expect(echeancierMoisService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMois>>();
      const echeancierMois = { id: 19935 };
      jest.spyOn(echeancierMoisService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMois });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(echeancierMoisService.update).toHaveBeenCalled();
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
