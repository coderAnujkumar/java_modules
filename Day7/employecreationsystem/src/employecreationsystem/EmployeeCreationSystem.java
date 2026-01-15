package employecreationsystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.ycpait.employecreationsystem.Manager;
import org.ycpait.employecreationsystem.WageEmployee;
import org.ycpait.studentmanagement.Exception.StudentNotFoundException;
import org.ycpait.studentmanagement.entity.Student;

public class EmployeeCreationSystem {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Employees e1=new Employees("Anuj",10000);
//		e1.showDetails();
//		Employees e2=new Employees("Aniket",1000000);
//		e2.showDetails();
//		Scanner sc=new Scanner(System.in);
//		int choice=-1;
//		Employees s=null;
//		do{
//			System.out.println("1.register new Employee");
//			System.out.println("2.Display Details");
//			System.out.println("-1 Exit");
//			choice=sc.nextInt();
//			switch(choice) {
//			case 1:
//				s=new Employees("Rushab",7860990);
//				break;
//			case 2:
//				if(s!=null) {
//					s.showDetails();
//					System.out.println(s);
//				}
//				break;
//			case -1:
//				System.out.println("thank you so much");
//				break;
//			}
//			
//		}while(choice!=-1);
		
//		WageEmployee w1=new WageEmployee("Anuj Kumar",100000,24,10);
//		w1.showDetails();
//		System.out.println();
//		Manager m1=new Manager("Aniket",938937,1387);
//		m1.showDetails();
//		
		
		System.out.println("----------------------");
	    
	      
	      int choice;
	      do {
	          System.out.println("\n--- Student Management System ---");
	          System.out.println("1. Register new student");
	          System.out.println("2. Show details");
	          System.out.println("3 Search Student");
	          System.out.println("4.Delete Student details");
	          System.out.println("5. Sort Students by marks");
	          System.out.println("6. Sort student by name ");
	          System.out.println("-1. Exit");
	          System.out.print("Enter your choice: ");
	          choice = sc.nextInt();

	          switch (choice) {
	              case 1:
	                  break;

	              case 2:
	                  
	                  
	                  break;
	              case 3:
	              	
	                  break;
	              case 4:
	            	  

	              
	                  break;
	              case 5:
	            	  
	            	  		
	              case 6:
//	            	  
	          }

	      } while (choice != -1);
	      sc.close();
	        
	    }
	

		
	

}
