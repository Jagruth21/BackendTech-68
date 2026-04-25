package com.Abstract;

public class VehicleDetails implements Vehicle{

	@Override
	public void VehType() {
		System.out.println("Lamborgini");
	}

	@Override
	public void Purchasedate() {
		System.out.println("21st May 2003");

	}

	@Override
	public void VehCost() {
		System.out.println("$4.65M");

	}

	@Override
	public void VehColor() {
		System.out.println("Bluish-Green");

		
	}

}
