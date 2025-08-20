import { Injectable } from '@angular/core';
import { Reservation } from '../models/reservation';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ReservationService {

  constructor(private http: HttpClient) {
    // let savedReservations = localStorage.getItem("reservations");
    // this.reservations = savedReservations? JSON.parse(savedReservations): [];

   }

  private apiUrl = 'http://localhost:3000'; 
  private reservations: Reservation[] = [];

  // CRUD

  getReservations(): Observable<Reservation[]>{
    return this.http.get<Reservation[]>(this.apiUrl + "/reservations");

    // return this.reservations;
  }

  // getReservation(id: string): Reservation | undefined {
  getReservation(id: string): Observable<Reservation> {
    return this.http.get<Reservation>(this.apiUrl + "/reservation/"+id);

    // return this.reservations.find(res => res.id === id);
  }

  addReservation(reservation: Reservation): void {
    reservation.id = Date.now().toString();
    this.reservations.push(reservation);
    console.log(reservation);
    // localStorage.setItem("reservations", JSON.stringify(this.reservations));
  }

  deleteReservation(id: string): Observable<void> {
  //  return this.http.delete<void>(this.apiUrl + "/reservation/"+id);
      return this.http.delete<void>(`${this.apiUrl}/reservation/${id}`);


    // let index = this.reservations.findIndex(res => res.id === id);
    // this.reservations.splice(index,1);
    // localStorage.setItem("reservations", JSON.stringify(this.reservations));
  }

  updateReservation(id: string, updatedReservation: Reservation): void {
    let index = this.reservations.findIndex(res => res.id === id);
    this.reservations[index] = updatedReservation;
    // localStorage.setItem("reservations", JSON.stringify(this.reservations));
  }
}
