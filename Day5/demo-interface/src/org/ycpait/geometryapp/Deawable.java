package org.ycpait.geometryapp;

public interface Deawable {
	void draw();
	// public static final int PX=1;
	// public static final PX=1;
	// static final int PX=1;
	int PX=1; // most preferred
	
}
interface Printable{
	void print();
	static void of() {}
	default void printFormate() {
		System.out.println("Default formate");
	}
}
class Circle implements Deawable,Printable{
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		System.out.println(PX);
		//PX=1;	
	}
	@Override
	public void print(){};
	public void printFormate() {
		System.out.println("Default");
	}
	
}

class main{
	public static void main(String[] args) {
		Deawable d;
		//d=new Drawable();//Error
	}
}