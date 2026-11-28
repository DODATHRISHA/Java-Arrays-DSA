package com.oops.Abstract;

public class Rectangle extends Shape2 {
	double length = 55;
	double breadth = 23;

	@Override
	public void calculateArea() {
		double Rectangle = length * breadth;
		System.out.println("Rectangle area is :" + Rectangle);

	}

}
