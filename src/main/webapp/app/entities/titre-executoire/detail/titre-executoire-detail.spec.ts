import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { TitreExecutoireDetail } from './titre-executoire-detail';

describe('TitreExecutoire Management Detail Component', () => {
  let comp: TitreExecutoireDetail;
  let fixture: ComponentFixture<TitreExecutoireDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./titre-executoire-detail').then(m => m.TitreExecutoireDetail),
              resolve: { titreExecutoire: () => of({ id: 4404 }) },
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
    fixture = TestBed.createComponent(TitreExecutoireDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load titreExecutoire on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', TitreExecutoireDetail);

      // THEN
      expect(instance.titreExecutoire()).toEqual(expect.objectContaining({ id: 4404 }));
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
