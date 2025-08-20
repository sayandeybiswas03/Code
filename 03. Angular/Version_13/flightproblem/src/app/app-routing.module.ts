import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AddFlightComponent } from './add-flight/add-flight.component';
import { DisplayFlightComponent } from './display-flight/display-flight.component';
import { DisplayPassengersComponent } from './display-passengers/display-passengers.component';
import { BookedFlightStatusComponent } from './booked-flight-status/booked-flight-status.component';
import { HomeComponentComponent } from './home-component/home-component.component';

const routes: Routes = [
  {
    path: 'home',
    component: HomeComponentComponent,
    children: [
      { path: 'addFlight', component: AddFlightComponent },
      { path: 'displayFlight', component: DisplayFlightComponent },
      { path: 'displayPassengers', component: DisplayPassengersComponent },
      { path: 'bookedFlightStatus', component: BookedFlightStatusComponent },
      { path: '', redirectTo: 'addFlight', pathMatch: 'full' }
    ]
  },
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: '**', redirectTo: '/home' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
