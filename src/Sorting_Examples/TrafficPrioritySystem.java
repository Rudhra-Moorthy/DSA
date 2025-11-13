package Sorting_Examples;

// 1. Insertion Sort

import java.util.Arrays;

public class TrafficPrioritySystem {

	public static void main(String[] args) {

		Vehicle[] vehicles = { new Vehicle("Car", 2), new Vehicle("Ambulance", 1), new Vehicle("Bike", 5),
				new Vehicle("Bus", 3), new Vehicle("Police", 4) };

		Vehicle[] priorityWise = sort(vehicles);

		System.out.println("Vehicles Sorted by Priority: ");
		Arrays.stream(priorityWise).forEach(System.out::println);

	}

	private static Vehicle[] sort(Vehicle[] vehicles) {

		int n = vehicles.length;
		for (int i = 1; i < n; i++) {
			Vehicle key = vehicles[i];
			int j = i - 1;

			while (j >= 0 && vehicles[j].getType().charAt(0) > key.getType().charAt(0)
					&& vehicles[j].getPriority() > key.getPriority()) {
				vehicles[j + 1] = vehicles[j];
				j--;
			}
			vehicles[j + 1] = key;
		}

		return vehicles;
	}

}
