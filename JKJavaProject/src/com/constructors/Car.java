package com.constructors;

class Vehicle {
	String Brand;

	Vehicle(String Brand) {
		this.Brand = Brand;
		System.out.println("Vehicle constructor called:");
	}
}

public class Car extends Vehicle {

	int ModelYear;

	Car(String Brand, int ModelYear) {
		super(Brand);
		this.Brand = Brand;
		this.ModelYear = ModelYear;
		System.out.println("Car constructor called:");
		display();
	}

	class Electric_Car extends Car {

		Electric_Car(String Brand, int ModelYear) {
			super(Brand, ModelYear);
			this.ModelYear = ModelYear;
			this.Brand = Brand;
			
		}
	}

	public static void main(String[] args) {
		Car c = new Car("TATA(SIERRA)", 2025);
	}

	void display() {
		System.out.println("BRAND: " + Brand);
		System.out.println("MODEL_YEAR: " + ModelYear);

	}

}
