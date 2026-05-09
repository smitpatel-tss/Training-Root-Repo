import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Banklist } from './banklist';

describe('Banklist', () => {
  let component: Banklist;
  let fixture: ComponentFixture<Banklist>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Banklist]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Banklist);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
