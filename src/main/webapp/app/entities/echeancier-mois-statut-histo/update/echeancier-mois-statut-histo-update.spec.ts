import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IEcheancierMoisStatutHisto } from '../echeancier-mois-statut-histo.model';
import { EcheancierMoisStatutHistoService } from '../service/echeancier-mois-statut-histo.service';

import { EcheancierMoisStatutHistoFormService } from './echeancier-mois-statut-histo-form.service';
import { EcheancierMoisStatutHistoUpdate } from './echeancier-mois-statut-histo-update';

describe('EcheancierMoisStatutHisto Management Update Component', () => {
  let comp: EcheancierMoisStatutHistoUpdate;
  let fixture: ComponentFixture<EcheancierMoisStatutHistoUpdate>;
  let activatedRoute: ActivatedRoute;
  let echeancierMoisStatutHistoFormService: EcheancierMoisStatutHistoFormService;
  let echeancierMoisStatutHistoService: EcheancierMoisStatutHistoService;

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

    fixture = TestBed.createComponent(EcheancierMoisStatutHistoUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    echeancierMoisStatutHistoFormService = TestBed.inject(EcheancierMoisStatutHistoFormService);
    echeancierMoisStatutHistoService = TestBed.inject(EcheancierMoisStatutHistoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const echeancierMoisStatutHisto: IEcheancierMoisStatutHisto = { id: 24923 };

      activatedRoute.data = of({ echeancierMoisStatutHisto });
      comp.ngOnInit();

      expect(comp.echeancierMoisStatutHisto).toEqual(echeancierMoisStatutHisto);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMoisStatutHisto>>();
      const echeancierMoisStatutHisto = { id: 25093 };
      jest.spyOn(echeancierMoisStatutHistoFormService, 'getEcheancierMoisStatutHisto').mockReturnValue(echeancierMoisStatutHisto);
      jest.spyOn(echeancierMoisStatutHistoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMoisStatutHisto });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancierMoisStatutHisto }));
      saveSubject.complete();

      // THEN
      expect(echeancierMoisStatutHistoFormService.getEcheancierMoisStatutHisto).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(echeancierMoisStatutHistoService.update).toHaveBeenCalledWith(expect.objectContaining(echeancierMoisStatutHisto));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMoisStatutHisto>>();
      const echeancierMoisStatutHisto = { id: 25093 };
      jest.spyOn(echeancierMoisStatutHistoFormService, 'getEcheancierMoisStatutHisto').mockReturnValue({ id: null });
      jest.spyOn(echeancierMoisStatutHistoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMoisStatutHisto: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: echeancierMoisStatutHisto }));
      saveSubject.complete();

      // THEN
      expect(echeancierMoisStatutHistoFormService.getEcheancierMoisStatutHisto).toHaveBeenCalled();
      expect(echeancierMoisStatutHistoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEcheancierMoisStatutHisto>>();
      const echeancierMoisStatutHisto = { id: 25093 };
      jest.spyOn(echeancierMoisStatutHistoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ echeancierMoisStatutHisto });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(echeancierMoisStatutHistoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
