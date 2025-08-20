import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from '../../node_modules/rxjs';


@Injectable({
  providedIn: 'root'
})
export class FlightserviceService {

  constructor(private http: HttpClient) { }

  private baseUrl = 'http://localhost:8080/flightproblem';

  public getAllFlights():Observable<any>{
    const url = `${this.baseUrl}/findAllFlights`;
    return this.http.get<any>(url);
  }

  public getAllPassengers():Observable<any>{
    const url = `${this.baseUrl}/findAllPassengers`;
    return this.http.get<any>(url);
  }

}
