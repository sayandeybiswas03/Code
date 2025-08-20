import { Component, OnInit } from '@angular/core';
import { FlightserviceService } from '../flightservice.service';
import { Passenger } from '../Passenger';

@Component({
  selector: 'app-display-passengers',
  templateUrl: './display-passengers.component.html',
  styleUrls: ['./display-passengers.component.css']
})
export class DisplayPassengersComponent implements OnInit {

  passengerList: Passenger[] = [];
  exception: any;

  constructor(private flightService: FlightserviceService) { }

  ngOnInit(): void {
    this.getAllPassengers();
  }

  getAllPassengers() {
    this.flightService.getAllPassengers().subscribe({
      next: (data: any) => {
        console.log("Passengers Received:", data);
        this.passengerList = data.data;
      },
      error: (err) => {
        this.exception = err.error?.error.message;
        console.error('Fetch error:', err);
      }
    });
  }

}
