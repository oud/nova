import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { EcheancierMoisDetail } from './echeancier-mois-detail';

describe('EcheancierMois Management Detail Component', () => {
  let comp: EcheancierMoisDetail;
  let fixture: ComponentFixture<EcheancierMoisDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./echeancier-mois-detail').then(m => m.EcheancierMoisDetail),
              resolve: { echeancierMois: () => of({ id: 19935 }) },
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
    fixture = TestBed.createComponent(EcheancierMoisDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load echeancierMois on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EcheancierMoisDetail);

      // THEN
      expect(instance.echeancierMois()).toEqual(expect.objectContaining({ id: 19935 }));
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
