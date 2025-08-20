package com.tcs.flightproblem.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.tcs.flightproblem.dto.FlightDto;
import com.tcs.flightproblem.dto.PassengerDto;
import com.tcs.flightproblem.dto.ResponseDto;
import com.tcs.flightproblem.exception.service.FlightProblemServiceException;

public interface FlightService {

	List<FlightDto> findAllFlights() throws FlightProblemServiceException;

	FlightDto addFlight(FlightDto flightDto) throws FlightProblemServiceException;

}
