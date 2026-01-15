package org.ycpait.studentmanagement;
import java.util.*;

import org.ycpait.studentmanagement.Exception.StudentNotFoundException;
import org.ycpait.studentmanagement.entity.Student;

public class StudentManagmentApplication {

    public static void main(String[] args) {
    	
    	
//    	System.out.println("User pass value ");
//        Scanner sc = new Scanner(System.in);
//        Student[] students = new Student[2];
//        int count = 0;
//        int choice;
//        int index=0;

//        do {
//            System.out.println("\n--- Student Management System ---");
//            System.out.println("1. Register new student");
//            System.out.println("2. Show details");
//            System.out.println("-1. Exit");
//            System.out.print("Enter your choice: ");
//            choice = sc.nextInt();
//
//            switch (choice) {
//                case 1:
//                	
//                        System.out.print("Enter Student ID: ");
//                        int rollNumber = sc.nextInt();
//                        sc.nextLine();
//                        System.out.print("Enter Student Name:");
//                        String name = sc.nextLine();
//                        System.out.print("Enter Student Marks:");
//                        int Marks = sc.nextInt();
//                        sc.nextLine();
//                        students[count] = new Student(rollNumber,name,Marks);
//                        count++;
//                    break;
//
//                case 2:
//                    System.out.println("--- Registered Students ---");
//                    
//                    for (int i = 0; i < count; i++) {
//                       students[i].display();
//                       System.out.println("---------------------");
//                    }
//                    
//                    
//                    break;
//
//                case -1:
//                    System.out.println("Exiting...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice! Try again.");
//            }
//
//        } while (choice != -1);
//
//        sc.close();
        
        System.out.println("----------------------");
        Student[] students = new Student[2];
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int choice;
        int index=0;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Register new student");
            System.out.println("2. Show details");
            System.out.println("3 Search Student");
            System.out.println("-1. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                        if(index<=students.length) {
                        	students[index]=new Student(1,"Anuj",99.9f);
                        	index++;
                            System.out.println("Student registered successfully!");
                        }
                        else {
                        	System.err.println("limit Exceeded");
                        }
                        
              
                    break;

                case 2:
                    System.out.println("--- Registered Students ---");
                    
                    for(Student stu: students) {
                    	if(stu!=null) {
                    		System.out.println(stu);
                    	}
                    }
                    
                    break;
                case 3:
                	System.out.println("enter roll number");
                	int r=sc.nextInt();
                	
                	 boolean found = false;
                	 // search student in an array;
                	for(Student foundSudent:students) {
                		if(foundSudent!=null) {
                			// if student roll from array is eq to accept 
                			if(foundSudent.getRollNumber()==r) {
                				System.out.println(foundSudent);
                				found = true;
                				break;
                			}
                		}
                	}
                	
                	if (!found) {
                		//Generate user define exception ; 
                        try {
                        	StudentNotFoundException e=new StudentNotFoundException("Student with roll number "+ r +" not found!");
                            throw e;
                        } catch (StudentNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;

                case -1:
                    System.out.println("Existing...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != -1);
        sc.close();
        
    }
}
