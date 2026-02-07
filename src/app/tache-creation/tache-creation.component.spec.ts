import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TacheCreationComponent } from './tache-creation.component';

describe('TacheCreationComponent', () => {
  let component: TacheCreationComponent;
  let fixture: ComponentFixture<TacheCreationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ TacheCreationComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TacheCreationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
