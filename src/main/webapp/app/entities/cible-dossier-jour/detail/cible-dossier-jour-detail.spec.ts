import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { CibleDossierJourDetail } from './cible-dossier-jour-detail';

describe('CibleDossierJour Management Detail Component', () => {
  let comp: CibleDossierJourDetail;
  let fixture: ComponentFixture<CibleDossierJourDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./cible-dossier-jour-detail').then(m => m.CibleDossierJourDetail),
              resolve: { cibleDossierJour: () => of({ id: 26180 }) },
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
    fixture = TestBed.createComponent(CibleDossierJourDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load cibleDossierJour on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', CibleDossierJourDetail);

      // THEN
      expect(instance.cibleDossierJour()).toEqual(expect.objectContaining({ id: 26180 }));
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
