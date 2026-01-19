import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { EcheancierMoisCreanceDetail } from './echeancier-mois-creance-detail';

describe('EcheancierMoisCreance Management Detail Component', () => {
  let comp: EcheancierMoisCreanceDetail;
  let fixture: ComponentFixture<EcheancierMoisCreanceDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./echeancier-mois-creance-detail').then(m => m.EcheancierMoisCreanceDetail),
              resolve: { echeancierMoisCreance: () => of({ id: 5082 }) },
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
    fixture = TestBed.createComponent(EcheancierMoisCreanceDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load echeancierMoisCreance on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EcheancierMoisCreanceDetail);

      // THEN
      expect(instance.echeancierMoisCreance()).toEqual(expect.objectContaining({ id: 5082 }));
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
