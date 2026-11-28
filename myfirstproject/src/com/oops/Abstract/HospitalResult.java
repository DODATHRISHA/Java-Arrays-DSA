package com.oops.Abstract;

public class HospitalResult {

	public static void main(String[] args) {
		GovernmentHospital g = new GovernmentHospital();
		g.hospitalName = "gov";
		g.location = "hyd";
		g.treatPatient();
		g.calculateBill();
		g.displayDetails();

		PrivateHospital p = new PrivateHospital();
		System.out.println("*********************");
		p.hospitalName = "gov";
		p.location = "hyd";
		p.treatPatient();
		p.calculateBill();
		p.displayDetails();

	}

}
