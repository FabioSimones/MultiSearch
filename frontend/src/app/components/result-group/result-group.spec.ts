import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ResultGroup } from './result-group';

describe('ResultGroup', () => {
  let component: ResultGroup;
  let fixture: ComponentFixture<ResultGroup>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ResultGroup],
    }).compileComponents();

    fixture = TestBed.createComponent(ResultGroup);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
