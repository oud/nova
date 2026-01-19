import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';

import { FaIconLibrary } from '@fortawesome/angular-fontawesome';
import { faArrowLeft, faPencilAlt } from '@fortawesome/free-solid-svg-icons';
import { TranslateModule } from '@ngx-translate/core';
import { of } from 'rxjs';

import { BeneficiaireDetail } from './beneficiaire-detail';

describe('Beneficiaire Management Detail Component', () => {
  let comp: BeneficiaireDetail;
  let fixture: ComponentFixture<BeneficiaireDetail>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./beneficiaire-detail').then(m => m.BeneficiaireDetail),
              resolve: { beneficiaire: () => of({ id: 16959 }) },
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
    fixture = TestBed.createComponent(BeneficiaireDetail);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load beneficiaire on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', BeneficiaireDetail);

      // THEN
      expect(instance.beneficiaire()).toEqual(expect.objectContaining({ id: 16959 }));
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
