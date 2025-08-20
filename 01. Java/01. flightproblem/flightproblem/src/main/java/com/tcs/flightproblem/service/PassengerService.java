package com.tcs.flightproblem.service;

import java.util.List;

import com.tcs.flightproblem.dto.PassengerDto;
import com.tcs.flightproblem.exception.service.FlightProblemServiceException;

public interface PassengerService {

	PassengerDto addPassenger(PassengerDto passengerDto) throws FlightProblemServiceException;

	PassengerDto assignFlight(String passengerName, String flightName) throws FlightProblemServiceException;

	List<PassengerDto> findAllPassengers() throws FlightProblemServiceException;

}
