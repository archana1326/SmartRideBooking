package com.srbs.model;
public class PoolRide extends Ride {

	public PoolRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}

	public double calculateFare() {
		double fare = getBaseFare() + (getDistance() * 8);
		double discount = fare * 20 / 100;
		double totalFare = fare - discount;
		return totalFare;
	}
}