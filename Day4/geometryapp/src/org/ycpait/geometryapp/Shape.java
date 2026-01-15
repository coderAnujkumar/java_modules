package org.ycpait.geometryapp;

public abstract class Shape {
	protected String color;

	public Shape(String color) {
		super();
		this.color = color;
	}
	public void draw() {
		System.out.println("Shap drawn using color = "+this.color);
	}
	public  abstract float calculateArea();

}
