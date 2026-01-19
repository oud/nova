import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { StatutProcedureDetail } from './statut-procedure-detail';

describe('StatutProcedure Management Detail Component', () => {
  let comp: StatutProcedureDetail;
  let fixture: ComponentFixture<StatutProcedureDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./statut-procedure-detail').then(m => m.StatutProcedureDetail),
              resolve: { statutProcedure: () => of({ id: 1459 }) },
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
    fixture = TestBed.createComponent(StatutProcedureDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load statutProcedure on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', StatutProcedureDetail);

      // THEN
      expect(instance.statutProcedure()).toEqual(expect.objectContaining({ id: 1459 }));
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
