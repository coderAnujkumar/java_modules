package com.example5;

import java.util.Scanner;

public class AgeCheck {
	public static  void CheckAge (int age)throws InvalidAgeException{
		if(age>18) {
			System.out.println("Age is greater then 18 ");
		}
		else {
			throw new InvalidAgeException("you enter age is smaller");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter Age of student");
		int age=sc.nextInt();
		try {
			AgeCheck.CheckAge(age);
		} catch (InvalidAgeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			System.out.println("code run fine");
		}
		
	}
	
}
