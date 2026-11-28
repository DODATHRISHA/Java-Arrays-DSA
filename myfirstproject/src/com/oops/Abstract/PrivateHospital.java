package com.oops.Abstract;

public class PrivateHospital extends Hospital {
	int injection = 150;
	int checking = 100;

	@Override
	public void treatPatient() {
		System.out.println("fevar patient");

	}

	@Override
	public void calculateBill() {
		int total1 = injection + checking;
		System.out.println("bill:" + total1);

	}
	
	public void displayDetails() {
		System.out.println(" hospitalName:" + hospitalName);
		System.out.println(" location:" + location);
	}

}
