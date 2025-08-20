package com.tcs.flightproblem.dto;

import java.util.Objects;

public class PassengerDto {
	private long passengerId;
	private String passengerName;
	private int passengerAge;
	
	private FlightDto flightDto;
	
	public PassengerDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public PassengerDto(long passengerId, String passengerName, int passengerAge) {
		super();
		this.passengerId = passengerId;
		this.passengerName = passengerName;
		this.passengerAge = passengerAge;
	}

	public PassengerDto(long passengerId, String passengerName, int passengerAge, FlightDto flightDto) {
		super();
		this.passengerId = passengerId;
		this.passengerName = passengerName;
		this.passengerAge = passengerAge;
		this.flightDto = flightDto;
	}

	public long getPassengerId() {
		return passengerId;
	}

	public void setPassengerId(long passengerId) {
		this.passengerId = passengerId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public int getPassengerAge() {
		return passengerAge;
	}

	public void setPassengerAge(int passengerAge) {
		this.passengerAge = passengerAge;
	}

	public FlightDto getFlightDto() {
		return flightDto;
	}

	public void setFlightDto(FlightDto flightDto) {
		this.flightDto = flightDto;
	}

	@Override
	public String toString() {
		return "PassengerDto [passengerId=" + passengerId + ", passengerName=" + passengerName + ", passengerAge="
				+ passengerAge + ", flightDto=" + flightDto + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(flightDto, passengerAge, passengerId, passengerName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PassengerDto other = (PassengerDto) obj;
		return Objects.equals(flightDto, other.flightDto) && passengerAge == other.passengerAge
				&& passengerId == other.passengerId && Objects.equals(passengerName, other.passengerName);
	}

}
