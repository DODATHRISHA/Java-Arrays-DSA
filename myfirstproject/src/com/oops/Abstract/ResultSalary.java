package com.oops.Abstract;

public class ResultSalary {

	public static void main(String[] args) {
		FullTimeEmployee f = new FullTimeEmployee();
		System.out.println("*****full time info****");
		f.dailySalary = 500;
		f.workingdays = 30;
		f.calculateSalary();

		PartTimeEmployee p = new PartTimeEmployee();
		System.out.println("****part time info*****");
		p.dailySalary = 250;
		p.workingdays = 30;
		p.calculateSalary();

	}

}
