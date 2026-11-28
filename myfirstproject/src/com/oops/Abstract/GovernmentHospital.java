package com.oops.Abstract;

public class GovernmentHospital extends Hospital {
	int injection = 50;
	int checking = 50;

	@Override
	public void treatPatient() {
		System.out.println("fevar patient");

	}

	@Override
	public void calculateBill() {
		int total = injection + checking;
		System.out.println("bill:" + total);

	}

	public void displayDetails() {
		System.out.println(" hospitalName:" + hospitalName);
		System.out.println(" location:" + location);
	}

}
