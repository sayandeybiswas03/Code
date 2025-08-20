package com.tcs.flightproblem.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.tcs.flightproblem.dto.FlightDto;
import com.tcs.flightproblem.dto.PassengerDto;
import com.tcs.flightproblem.dto.ResponseDto;
import com.tcs.flightproblem.entity.Flight;
import com.tcs.flightproblem.exception.service.FlightNotSavedException;
import com.tcs.flightproblem.exception.service.FlightProblemServiceException;
import com.tcs.flightproblem.exception.service.NoFlightsFoundException;
import com.tcs.flightproblem.repository.FlightRepository;
import com.tcs.flightproblem.repository.PassengerRepository;
import com.tcs.flightproblem.service.FlightService;

@Service
public class FlightServiceImpl implements FlightService{

	@Autowired
	PassengerRepository passengerRepository;
	@Autowired
	FlightRepository flightRepository;

	@Override
	public FlightDto addFlight(FlightDto flightDto) throws FlightProblemServiceException{
		Flight flight=new Flight();
		FlightDto addedFlightDto=new FlightDto();
		
		flight.setFlightName(flightDto.getFlightName());
		
		flightRepository.save(flight);		
		Flight findAddedFlight=flightRepository.findFlightByName(flight.getFlightName());
		
		if(findAddedFlight == null) {
			throw new FlightNotSavedException("Flight Not Added");
		}	
		else {
			addedFlightDto.setFlightId(findAddedFlight.getFlightId());
			addedFlightDto.setFlightName(findAddedFlight.getFlightName());
		}
		
		return addedFlightDto;
	}
	
	@Override
	public  List<FlightDto> findAllFlights() throws FlightProblemServiceException{
		List<FlightDto> flightsDto=new ArrayList<FlightDto>();
		List<Flight> flightList=flightRepository.findAll();
		
		if(flightList == null || flightList.isEmpty()) {
			throw new NoFlightsFoundException("No Flights Found");
		}
		else {
			for(Flight flight:flightList)
			{
				FlightDto flightDto=new FlightDto(flight.getFlightId(), flight.getFlightName());
				flightsDto.add(flightDto);
			}
		}
		
		return flightsDto;
	}

}
