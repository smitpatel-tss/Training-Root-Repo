import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Officerlist } from './officerlist';

describe('Officerlist', () => {
  let component: Officerlist;
  let fixture: ComponentFixture<Officerlist>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Officerlist]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Officerlist);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
