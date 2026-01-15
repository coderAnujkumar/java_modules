package org.ycp.studentmanagmentapp.entity;

public class Student {
	private int rollNumber;
	private Address postalAddress;
	private Trainer instruction;
	
	public Student(int rollNumber, Address postalAddress) {
		super();
		this.rollNumber = rollNumber;
		this.postalAddress = postalAddress;
	}


	public void setInstruction(Trainer instruction) {
		this.instruction = instruction;
	}


	public Address getPostalAddress() {
		return postalAddress;
	}


	public void setPostalAddress(Address postalAddress) {
		this.postalAddress = postalAddress;
	}
	
}

