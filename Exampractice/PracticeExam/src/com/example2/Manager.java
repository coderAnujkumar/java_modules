package com.example2;

//2. Inheritance + Method Overriding
//Create a program using Single Inheritance:
// Class Employee → name, id, salary
// Class Manager → inherits salary, adds incentive
// Override a method calculateSalary()
//Demonstrate overriding in main().
public class Manager extends Employee {
private double incentive;
	public Manager(String name, int id, int salary,double incentive) {
		super(name, id, salary);
		this.incentive=incentive;
	
		// TODO Auto-generated constructor stub
	}
	@Override
	public  double calculateSalary() {
		return salary+incentive;
	}
	
	

}
