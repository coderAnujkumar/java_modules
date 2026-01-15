package com.example4;

public class Report implements Printable , Showable{

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("Print called");
		
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("Show called");
	}
	public void display() {
		print();
		show();
		System.out.println("Diplay function called");
	}
}
