package com.srbs.main;
import com.srbs.model.MiniRide;
import com.srbs.model.PoolRide;
import com.srbs.model.PrimeRide;
import com.srbs.model.Ride;
import com.srbs.service.RideService;

public class MainApp {

	public static void main(String[] args) {

		Ride[] rides = new Ride[3];

		rides[0] = new MiniRide(1, 10, 50);
		rides[1] = new PrimeRide(2, 12, 45);
		rides[2] = new PoolRide(3, 10, 40);

		for (int i = 0; i < rides.length; i++) {
			rides[i].displayRideDetails();
		}

		RideService service = new RideService();

		double totalRevenue = service.calculateTotalRevenue(rides);
		System.out.println("Total Revenue: " + totalRevenue);

		Ride highestRide = service.findHighestFareRide(rides);
		System.out.println("Highest Fare Ride:");
		highestRide.displayRideDetails();
	}
}