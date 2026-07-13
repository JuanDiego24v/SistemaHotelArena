import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LoadingTour } from './loading-tour';

describe('LoadingTour', () => {
  let component: LoadingTour;
  let fixture: ComponentFixture<LoadingTour>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LoadingTour],
    }).compileComponents();

    fixture = TestBed.createComponent(LoadingTour);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
