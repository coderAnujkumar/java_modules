package geometryapp;

public class Shape {
	protected String color;

	public Shape(String color) {
		super();
		this.color = color;
	}
	public void draw() {
		System.out.println("Shap drawn using color = "+this.color);
	}
	
	
}
