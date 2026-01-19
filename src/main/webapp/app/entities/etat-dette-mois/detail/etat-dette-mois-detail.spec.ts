import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { EtatDetteMoisDetail } from './etat-dette-mois-detail';

describe('EtatDetteMois Management Detail Component', () => {
  let comp: EtatDetteMoisDetail;
  let fixture: ComponentFixture<EtatDetteMoisDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./etat-dette-mois-detail').then(m => m.EtatDetteMoisDetail),
              resolve: { etatDetteMois: () => of({ id: 1728 }) },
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
    fixture = TestBed.createComponent(EtatDetteMoisDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load etatDetteMois on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EtatDetteMoisDetail);

      // THEN
      expect(instance.etatDetteMois()).toEqual(expect.objectContaining({ id: 1728 }));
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
