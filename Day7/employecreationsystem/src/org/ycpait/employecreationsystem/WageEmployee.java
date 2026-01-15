package org.ycpait.employecreationsystem;

public class WageEmployee extends Employees{
	private int hours;
	private int rate;
	public WageEmployee(String name, double basicSalary, int hours, int rate) {
		super(name, basicSalary);
		this.hours = hours;
		this.rate = rate;
	} 
	
	public double calculatorSalary() {
		return getBasicSalary()+hours*rate;
	}
	public void showDetails() {
		super.showDetails();
		System.out.println(hours);
		System.out.println(rate);
	}

}
