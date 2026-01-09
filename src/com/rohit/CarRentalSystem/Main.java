package com.rohit.CarRentalSystem;

public class Main {
	
	 public static void main(String[] args) {
	        CarRentalSystem rentalSystem = new CarRentalSystem();

	        Car car1 = new Car("C001", "Mahindra", "Thar", 120.0); 
	        Car car2 = new Car("C002", "Maruti Suzuki", "Swift", 90.0);
	        Car car3 = new Car("C003", "Hyundai", "Creta", 100.0);
	        rentalSystem.addCar(car1);
	        rentalSystem.addCar(car2);
	        rentalSystem.addCar(car3);

	        rentalSystem.menu();
	    }

}
