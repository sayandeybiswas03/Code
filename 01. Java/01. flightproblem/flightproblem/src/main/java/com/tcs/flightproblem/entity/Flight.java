package com.tcs.flightproblem.entity;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Flight {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long flightId;
	private String flightName;

	@OneToMany(mappedBy = "flight", cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
	private List<Passenger> passengers;

	public Flight() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Flight(long flightId, String flightName, List<Passenger> passengers) {
		super();
		this.flightId = flightId;
		this.flightName = flightName;
		this.passengers = passengers;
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

	public List<Passenger> getPassengers() {
		return passengers;
	}

	public void setPassengers(List<Passenger> passengers) {
		this.passengers = passengers;
	}

	@Override
	public String toString() {
		return "Flight [flightId=" + flightId + ", flightName=" + flightName + ", passengers=" + passengers + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(flightId, flightName, passengers);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Flight other = (Flight) obj;
		return flightId == other.flightId && Objects.equals(flightName, other.flightName)
				&& Objects.equals(passengers, other.passengers);
	}
	
}
