package com.example3;

public class Circle extends Shape{
	private double radius;
	
	public Circle(double radius) {
		super();
		this.radius = radius;
	}

	@Override
	public void areas() {
		// TODO Auto-generated method stub
		double Area=Math.PI*radius*radius;
		System.out.println("Area of Circle: " + Area);
		
	}

	@Override
	public void Perimeter() {
		// TODO Auto-generated method stub
		double Pera=2*Math.PI*radius;
		System.out.println("Area of Circle: " + Pera);
	}

}
