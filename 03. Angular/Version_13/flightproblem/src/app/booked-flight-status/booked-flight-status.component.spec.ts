import { ComponentFixture, TestBed } from '@angular/core/testing';

import { BookedFlightStatusComponent } from './booked-flight-status.component';

describe('BookedFlightStatusComponent', () => {
  let component: BookedFlightStatusComponent;
  let fixture: ComponentFixture<BookedFlightStatusComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ BookedFlightStatusComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(BookedFlightStatusComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
