package org.ycpait.studentmanagement.entity;

import java.io.Serializable;
import java.util.Comparator;

public class Student implements Serializable,Comparable<Student> {
	//atributes
	private static int count;
	protected int rollNumber;
	private String name;
	private float marks;
	 Student(){
		 System.out.println("after");
		 this.name="Anuj";
		 this.rollNumber=1;
		 this.marks=90;
	 }
	 public Student(String name,float marks){
		 	count++;
		 	this.name=name;
			this.rollNumber=count;
			this.marks=marks;
	 }
	
	private static void setCount(int count) {
		Student.count = count;
	}
	public int getRollNumber() {
		return rollNumber;
	}
	 public void setRollNumber(int rollNumber) {
		 this.rollNumber = rollNumber;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public float getMarks() {
		 return marks;
	 }
	 public void setMarks(float marks) {
		 this.marks = marks;
	 }
	void display(){
		System.out.println("Roll Number of a student="+this.rollNumber);
		System.out.println("Name of a student is ="+name);
		System.out.println("Marks of student="+this.marks);
		
	}
//	void accept(int rollNumber,String name,float marks){
//		this.name=name;
//		this.rollNumber=rollNumber;
//		this.marks=marks;
//	}
//	
//	void display(String format) {
//		System.out.println("RollNumber\tName\t marks");
//		for(int i=1;i<17;i++) {
//			System.out.print(format);
//		}
//		System.out.println();
//		System.out.println(this.rollNumber+" \t       " + this.name + "\t  "+ this.marks+"\t ");
//		
//	}
	
	public static  int getCount() {
		return count;
	}
	
	@Override // Optional but recommended annotation
    public String toString() {
        return "Person [name=" + name + ", RollNumber=" + rollNumber +", marks"+ marks +"]";
    }
	
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		
		return (int) (marks-o.marks);
	}
	
	@Override
	public int hashCode() {
		return this.name.length();
	}
	@Override
	public boolean equals(Object o){
	    Student s=(Student)o;
	    return this.name.equals(s.name); 
	 
	    }
	
}



