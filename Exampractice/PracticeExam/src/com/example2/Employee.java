package com.example2;
/*2. Inheritance + Method Overriding
Create a program using Single Inheritance:
 Class Employee → name, id, salary
 Class Manager → inherits salary, adds incentive
 Override a method calculateSalary()
Demonstrate overriding in main().*/
public class Employee {
	protected String Name;
	protected int id;
	protected double salary;
	public Employee(String name, int id, int salary) {
		Name = name;
		this.id = id;
		this.salary = salary;
	}
	public double calculateSalary() {
		return salary;
	}
	
	
}
