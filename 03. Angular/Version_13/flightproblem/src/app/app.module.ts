import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { AddFlightComponent } from './add-flight/add-flight.component';
import { DisplayFlightComponent } from './display-flight/display-flight.component';
import { DisplayPassengersComponent } from './display-passengers/display-passengers.component';
import { BookedFlightStatusComponent } from './booked-flight-status/booked-flight-status.component';
import { HomeComponentComponent } from './home-component/home-component.component';
import { HttpClientModule } from '@angular/common/http';

@NgModule({
  declarations: [
    AppComponent,
    AddFlightComponent,
    DisplayFlightComponent,
    DisplayPassengersComponent,
    BookedFlightStatusComponent,
    HomeComponentComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule 
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
