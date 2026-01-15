package org.ycpait.geometryapp;

public interface printable {
	void print();
	static void of() {}
	default void printFormate() {
		System.out.println("Default printFormate");
	}
}
