package com.tcs.flightproblem.dto;

import java.util.Objects;

public class FlightDto {
	private long flightId;
	private String flightName;
	
	public FlightDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FlightDto(long flightId, String flightName) {
		super();
		this.flightId = flightId;
		this.flightName = flightName;
	}

	public long getFlightId() {
		return flightId;
	}

	public void setFlightId(long flightId) {
		this.flightId = flightId;
	}

	public String getFlightName() {
		return flightName;
	}

	public void setFlightName(String flightName) {
		this.flightName = flightName;
	}

	@Override
	public String toString() {
		return "FlightDto [flightId=" + flightId + ", flightName=" + flightName + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(flightId, flightName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FlightDto other = (FlightDto) obj;
		return flightId == other.flightId && Objects.equals(flightName, other.flightName);
	}
	
}
