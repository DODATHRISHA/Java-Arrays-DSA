package com.oops.Abstract;

public class Circle extends Shape2 {
	double pi = 23.4;
	double radius = 35.6;

	@Override
	public void calculateArea() {
		double Circle = pi * radius * radius;
		System.out.println("the circle area is :" + Circle);
	}

}
