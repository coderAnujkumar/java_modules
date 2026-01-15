package org.ycpait.employecreationsystem;

public class Employees {
	private static int count;
	private int id;
	private String name;
	private double basicSalary;
	
	public Employees(String name,double basicSalary) {
		count++;
		this.setName(name);
		this.id=count;
		this.setBasicSalary(basicSalary);
	}
	
	void showDetails() {
		System.out.println(this.id);
		System.out.println(this.getName());
		System.out.println(this.getBasicSalary());
	}
	 public double calculatorSalary() {
		 return getBasicSalary();
	 }
	 
	 public String toString(){
		    return this.id+" "+ this.getName()+" "+ this.getBasicSalary();
		}

	 public double getBasicSalary() {
		return basicSalary;
	 }

	 public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	 }

	 public String getName() {
		return name;
	 }

	 public void setName(String name) {
		this.name = name;
	 }

}
