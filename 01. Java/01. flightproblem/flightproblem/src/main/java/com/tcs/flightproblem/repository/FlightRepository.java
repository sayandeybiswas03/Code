package com.tcs.flightproblem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tcs.flightproblem.entity.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer>{
	
	@Query(value="Select * from flight where flight_name=?1",nativeQuery=true)
	Flight findFlightByName(String flightName);
}
