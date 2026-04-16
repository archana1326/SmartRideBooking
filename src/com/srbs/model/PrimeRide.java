package com.srbs.model;


public class PrimeRide extends Ride {

	public PrimeRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}

	public double calculateFare() {
		double fare = getBaseFare() + (getDistance() * 15) + 50;
		return fare;
	}
}