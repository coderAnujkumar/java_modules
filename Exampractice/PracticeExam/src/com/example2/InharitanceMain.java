package com.example2;

public class InharitanceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee("Anuj", 101, 30000);
        System.out.println("Employee Salary: " + emp.calculateSalary());

        Manager mgr = new Manager("Rahul", 201, 50000, 10000);
        System.out.println("Manager Salary: " + mgr.calculateSalary());
	}

}
