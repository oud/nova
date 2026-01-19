import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { EcheancierMoisStatutHistoDetail } from './echeancier-mois-statut-histo-detail';

describe('EcheancierMoisStatutHisto Management Detail Component', () => {
  let comp: EcheancierMoisStatutHistoDetail;
  let fixture: ComponentFixture<EcheancierMoisStatutHistoDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./echeancier-mois-statut-histo-detail').then(m => m.EcheancierMoisStatutHistoDetail),
              resolve: { echeancierMoisStatutHisto: () => of({ id: 25093 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    });
    const library = TestBed.inject(FaIconLibrary);
    library.addIcons(faArrowLeft);
    library.addIcons(faPencilAlt);
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(EcheancierMoisStatutHistoDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load echeancierMoisStatutHisto on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EcheancierMoisStatutHistoDetail);

      // THEN
      expect(instance.echeancierMoisStatutHisto()).toEqual(expect.objectContaining({ id: 25093 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(globalThis.history.back).toHaveBeenCalled();
    });
  });
});
