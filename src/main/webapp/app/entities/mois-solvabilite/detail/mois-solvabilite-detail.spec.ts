import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { MoisSolvabiliteDetail } from './mois-solvabilite-detail';

describe('MoisSolvabilite Management Detail Component', () => {
  let comp: MoisSolvabiliteDetail;
  let fixture: ComponentFixture<MoisSolvabiliteDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./mois-solvabilite-detail').then(m => m.MoisSolvabiliteDetail),
              resolve: { moisSolvabilite: () => of({ id: 21001 }) },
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
    fixture = TestBed.createComponent(MoisSolvabiliteDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load moisSolvabilite on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', MoisSolvabiliteDetail);

      // THEN
      expect(instance.moisSolvabilite()).toEqual(expect.objectContaining({ id: 21001 }));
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
