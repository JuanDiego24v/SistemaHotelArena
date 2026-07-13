import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FloorSelector } from './floor-selector';

describe('FloorSelector', () => {
  let component: FloorSelector;
  let fixture: ComponentFixture<FloorSelector>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FloorSelector],
    }).compileComponents();

    fixture = TestBed.createComponent(FloorSelector);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
