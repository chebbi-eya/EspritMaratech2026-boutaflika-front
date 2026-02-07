import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ReunionCreationComponent } from './reunion-creation.component';

describe('ReunionCreationComponent', () => {
  let component: ReunionCreationComponent;
  let fixture: ComponentFixture<ReunionCreationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ReunionCreationComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ReunionCreationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
