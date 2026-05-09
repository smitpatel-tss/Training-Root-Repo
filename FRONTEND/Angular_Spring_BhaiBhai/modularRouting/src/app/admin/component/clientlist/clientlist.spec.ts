import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Clientlist } from './clientlist';

describe('Clientlist', () => {
  let component: Clientlist;
  let fixture: ComponentFixture<Clientlist>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Clientlist]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Clientlist);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
