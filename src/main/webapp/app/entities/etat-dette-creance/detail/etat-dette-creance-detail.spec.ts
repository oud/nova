import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { EtatDetteCreanceDetail } from './etat-dette-creance-detail';

describe('EtatDetteCreance Management Detail Component', () => {
  let comp: EtatDetteCreanceDetail;
  let fixture: ComponentFixture<EtatDetteCreanceDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./etat-dette-creance-detail').then(m => m.EtatDetteCreanceDetail),
              resolve: { etatDetteCreance: () => of({ id: 13430 }) },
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
    fixture = TestBed.createComponent(EtatDetteCreanceDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load etatDetteCreance on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EtatDetteCreanceDetail);

      // THEN
      expect(instance.etatDetteCreance()).toEqual(expect.objectContaining({ id: 13430 }));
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
