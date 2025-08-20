package com.tcs.flightproblem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tcs.flightproblem.entity.Passenger;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Integer>{
	
	@Query(value="Select * from passenger where passenger_name=?1",nativeQuery=true)
	Passenger findPassengerByName(String passengerName);
}
