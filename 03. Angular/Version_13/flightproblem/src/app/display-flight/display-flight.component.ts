import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FlightserviceService } from '../flightservice.service';
import { error } from 'console';
import { Flight } from '../Flight';


@Component({
  selector: 'app-display-flight',
  templateUrl: './display-flight.component.html',
  styleUrls: ['./display-flight.component.css']
})
export class DisplayFlightComponent implements OnInit {

  flightList: Flight[] = [];
  exception: any;

  constructor(private flightService: FlightserviceService) { }

  ngOnInit(): void {
      this.getAllFlights();
  }

  getAllFlights(): void {
    this.flightService.getAllFlights().subscribe({
      next: (data: any) => {
        console.log("Flights Received:", data);
        this.flightList = data.data;
      },
      error: (err) => {
        this.exception = err.error?.error.message;
        console.error('Fetch error:', err);
      }
    });
  }

}
