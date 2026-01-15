package com.example3;

public class Rectangle extends Shape{
	protected int length;
	protected int breadth;
	
	public Rectangle(int length, int breadth) {
		super();
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	public void areas() {
		// TODO Auto-generated method stub
		double Area=length*breadth; 
		System.out.println("Perimeter"+ Area);
	}

	@Override
	public void Perimeter() {
		// TODO Auto-generated method stub
		int Pera=2*(length+breadth);
		System.out.println("Perimeter"+ Pera);
	}

}
