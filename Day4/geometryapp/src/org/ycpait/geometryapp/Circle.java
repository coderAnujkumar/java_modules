package org.ycpait.geometryapp;

public class Circle extends Shape {
	private float radius;
//	private String color;
	
	public Circle(float radius, String color) {
		super(color);
		this.radius = radius;
		//this.color = color;
	}

	public float calculateArea() {
		return 3.14f*(radius)*(radius);
	}
	// Overridden method.
	public void draw() {
		super.draw();
		System.out.println("with radius = "+this.radius);
	}
	public float GetPi() {
		return 3.14f;
	}
}
