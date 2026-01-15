package geometryapp;

import org.ycpait.geometryapp.Circle;
import org.ycpait.geometryapp.Shape;

//import ycpait.org.geometryapp.Circle;
//import ycpait.org.geometryapp.Shape;

public class GeometryApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s;
		Circle c1=new Circle(2,"blue");
		s=c1;  // Up Casting 
		System.out.println("area of Circle = "+s.calculateArea());
		
//	    Rectangle r1=new Rectangle("blue",4,5);
//		r1.draw();
//		System.out.println("area of Rectangle is ="+ r1.calculateArea());
		
		Shape ss;
		Circle c2=new Circle(2,"blue");
		ss=c2; 
		c2=(Circle)s;
		c2.GetPi();
	}
}