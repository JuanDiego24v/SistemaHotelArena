import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SceneInfo } from './scene-info';

describe('SceneInfo', () => {
  let component: SceneInfo;
  let fixture: ComponentFixture<SceneInfo>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SceneInfo],
    }).compileComponents();

    fixture = TestBed.createComponent(SceneInfo);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
