package com.srbs.service;
import com.srbs.model.Ride;

public class RideService {

	public double calculateTotalRevenue(Ride[] rides) {
		double total = 0;

		for (int i = 0; i < rides.length; i++) {
			total = total + rides[i].calculateFare();
		}

		return total;
	}

	public Ride findHighestFareRide(Ride[] rides) {
		Ride highestRide = rides[0];

		for (int i = 1; i < rides.length; i++) {
			if (rides[i].calculateFare() > highestRide.calculateFare()) {
				highestRide = rides[i];
			}
		}

		return highestRide;
	}
}