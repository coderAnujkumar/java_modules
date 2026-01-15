package org.ycpait.geometryapp;

public class Rectangle extends Shape{
//	private String color;
	private float length;
	private float breadth;
	
	public Rectangle(String color, float length, float breadth) {
		super(color);
//		this.color = color;
		this.length = length;
		this.breadth = breadth;
	}
	public float calculateArea() {
		return length*breadth;
	}
	public void draw() {
		super.draw();
		System.out.println("Length and breadth = "+this.length +" , " + this.breadth);
	}
	
	

}
