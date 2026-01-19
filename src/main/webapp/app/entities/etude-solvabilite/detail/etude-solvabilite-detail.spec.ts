import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { EtudeSolvabiliteDetail } from './etude-solvabilite-detail';

describe('EtudeSolvabilite Management Detail Component', () => {
  let comp: EtudeSolvabiliteDetail;
  let fixture: ComponentFixture<EtudeSolvabiliteDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./etude-solvabilite-detail').then(m => m.EtudeSolvabiliteDetail),
              resolve: { etudeSolvabilite: () => of({ id: 7235 }) },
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
    fixture = TestBed.createComponent(EtudeSolvabiliteDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load etudeSolvabilite on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EtudeSolvabiliteDetail);

      // THEN
      expect(instance.etudeSolvabilite()).toEqual(expect.objectContaining({ id: 7235 }));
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
