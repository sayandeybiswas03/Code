package com.tcs.flightproblem.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.flightproblem.dto.FlightDto;
import com.tcs.flightproblem.dto.PassengerDto;
import com.tcs.flightproblem.entity.Flight;
import com.tcs.flightproblem.entity.Passenger;
import com.tcs.flightproblem.exception.service.FlightProblemServiceException;
import com.tcs.flightproblem.exception.service.NoPassengersFoundException;
import com.tcs.flightproblem.exception.service.NoSuchFlightFoundException;
import com.tcs.flightproblem.exception.service.NoSuchPassengerFoundException;
import com.tcs.flightproblem.exception.service.PassengerNotSavedException;
import com.tcs.flightproblem.repository.FlightRepository;
import com.tcs.flightproblem.repository.PassengerRepository;
import com.tcs.flightproblem.service.PassengerService;

import jakarta.transaction.Transactional;

@Service
public class PassengerServiceImpl implements PassengerService{
	
	@Autowired
	PassengerRepository passengerRepository;
	@Autowired
	FlightRepository flightRepository;
	
	@Override
	public PassengerDto addPassenger(PassengerDto passengerDto) throws FlightProblemServiceException {
		
		Passenger passenger = new Passenger();
		PassengerDto addedPassengerDto = new PassengerDto();
		
	    passenger.setPassengerName(passengerDto.getPassengerName());
	    passenger.setPassengerAge(passengerDto.getPassengerAge());
	    passenger.setFlight(null);

	    passengerRepository.save(passenger);
	    Passenger findSavedPassenger = passengerRepository.findPassengerByName(passenger.getPassengerName());
	    
	    if (findSavedPassenger == null) {
	    	throw new PassengerNotSavedException("Passenger Not Added");
	    }
	    else {
		    addedPassengerDto.setPassengerId(findSavedPassenger.getPassengerId());
		    addedPassengerDto.setPassengerName(findSavedPassenger.getPassengerName());
		    addedPassengerDto.setPassengerAge(findSavedPassenger.getPassengerAge());
	    }

	    return addedPassengerDto;
	}

	@Override
	public PassengerDto assignFlight(String passengerName, String flightName) throws FlightProblemServiceException {
		Passenger findPassenger = passengerRepository.findPassengerByName(passengerName);
		Flight findFlight = flightRepository.findFlightByName(flightName);
		
		PassengerDto assignedPassengerDto= new PassengerDto();
		FlightDto assignedFlightDto= new FlightDto();
		
		if(findPassenger == null){
			throw new NoSuchPassengerFoundException("No Such Passenger Found with given Name");
		}
		else {
			if(findFlight == null) {
				throw new NoSuchFlightFoundException("No Such Flight Found with given Name");
			}
			else {
				findPassenger.setFlight(findFlight);
				passengerRepository.save(findPassenger);
				
				Passenger findSavedPassenger = passengerRepository.findPassengerByName(passengerName);
				Flight findSavedFlight = flightRepository.findFlightByName(flightName);
				
				assignedFlightDto.setFlightId(findSavedFlight.getFlightId());
				assignedFlightDto.setFlightName(findSavedFlight.getFlightName());
				
				assignedPassengerDto.setPassengerId(findSavedPassenger.getPassengerId());
				assignedPassengerDto.setPassengerAge(findSavedPassenger.getPassengerAge());
				assignedPassengerDto.setPassengerName(findSavedPassenger.getPassengerName());
				assignedPassengerDto.setFlightDto(assignedFlightDto);
			}
		}
		return assignedPassengerDto;
	}

	@Override
	public List<PassengerDto> findAllPassengers() throws FlightProblemServiceException {
		List<PassengerDto> passengersDto=new ArrayList<PassengerDto>();
		List<Passenger> passengerList=passengerRepository.findAll();
		
		if(passengerList == null || passengerList.isEmpty()) {
			throw new NoPassengersFoundException("No Passengers Found");
		}
		else {
			for(Passenger passenger: passengerList)
			{
				FlightDto flightDto= null;
				if(passenger.getFlight() != null) {
					flightDto= new FlightDto();
					flightDto.setFlightId(passenger.getFlight().getFlightId());
					flightDto.setFlightName(passenger.getFlight().getFlightName());
				}
				
				PassengerDto passengerDto=new PassengerDto(passenger.getPassengerId(),passenger.getPassengerName(), passenger.getPassengerAge(), flightDto);
				passengersDto.add(passengerDto);
			}
		}	
		return passengersDto;
	}
}
