package com.tcs.flightproblem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.flightproblem.dto.FlightDto;
import com.tcs.flightproblem.dto.PassengerDto;
import com.tcs.flightproblem.dto.ResponseDto;
import com.tcs.flightproblem.exception.FlightProblemApplicationException;
import com.tcs.flightproblem.service.FlightService;
import com.tcs.flightproblem.service.PassengerService;

@CrossOrigin
@RestController
@RequestMapping("/flightproblem")
public class Controller {
	@Autowired
	FlightService flightService;
	@Autowired
	PassengerService passengerService;
	
//	API's

	@PostMapping("/addFlight")
	public ResponseEntity<ResponseDto<FlightDto>> addFlight(@RequestBody FlightDto flightDto) throws FlightProblemApplicationException{
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<FlightDto>(flightService.addFlight(flightDto), null, "Flight Successfully Added", true));
		
	}
	
	@PostMapping("/addPassenger")
	public ResponseEntity<ResponseDto<PassengerDto>> addPassenger(@RequestBody PassengerDto passengerDto) throws FlightProblemApplicationException{
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<PassengerDto>(passengerService.addPassenger(passengerDto), null, "Passenger Successfully Added", true));
		
	}
	
	@PutMapping("/assignFlight/{passengerName}/{flightName}")
	public ResponseEntity<ResponseDto<PassengerDto>> assignFlight(@PathVariable(value = "passengerName") String passengerName, @PathVariable(value = "flightName") String flightName) throws FlightProblemApplicationException{
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<PassengerDto>(passengerService.assignFlight(passengerName, flightName), null, "Passenger Successfully Added", true));
		
	}
	
	
	@GetMapping("/findAllFlights")
	public ResponseEntity<ResponseDto<List<FlightDto>>> findAllFlights() throws FlightProblemApplicationException {
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<List<FlightDto>>(flightService.findAllFlights(), null, "Flights Found", true));
	}
	
	@GetMapping("/findAllPassengers")
	public ResponseEntity<ResponseDto<List<PassengerDto>>> findAllPassengers() throws FlightProblemApplicationException {
		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto<List<PassengerDto>>(passengerService.findAllPassengers(), null, "Passengers Found", true));
	}
}
