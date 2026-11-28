package com.oops.Abstract;

public class PartTimeEmployee extends Employee2  {
	
	@Override
	public void calculateSalary() {
		int total = dailySalary * workingdays;
		System.out.println("PartTimeEmployee salary:"+total);
	}

}
