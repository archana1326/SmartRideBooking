package com.srbs.model;
public abstract class Ride {

	private int rideId;
	private double distance;
	private double baseFare;
	
	

	public Ride(int rideId, double distance, double baseFare) {
		this.rideId = rideId;
		
		
		setDistance(distance);
		setBaseFare(baseFare);
		
		
	}

	
	public int getRideId() {
		return rideId;
		
		
	}
	
	

	public void setRideId(int rideId) {
		this.rideId = rideId;
		
	}

	public double getDistance() {
		return distance;
	}

	
	
	public void setDistance(double distance) {
		
		if (distance > 0) {
			this.distance = distance;
			
		} 
		else {
			System.out.println("Distance should be greater than 0");
			
		}
	}

	public double getBaseFare() {
		return baseFare;
	}

	public void setBaseFare(double baseFare) {
		if (baseFare >= 0) {
			this.baseFare = baseFare;
		} else {
			System.out.println("Base fare should not be negative");
		}
	}

	public abstract double calculateFare();

	public void displayRideDetails() {
		System.out.println("Ride ID: " + rideId + " | Fare: " + calculateFare());
	}
}