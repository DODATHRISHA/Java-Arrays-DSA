package com.oops.Abstract;

public class FullTimeEmployee extends Employee2 {

	@Override
	public void calculateSalary() {
		int total = dailySalary * workingdays;
		System.out.println("FullTimeEmployee salary :" + total);

	}

}
