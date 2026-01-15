package org.ycpait.studentmanagement;
import java.util.*;
import java.util.stream.Stream;

import org.ycpait.studentmanagement.DAO.Impl.StudentDaoImpl;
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
        
//        System.out.println("----------------------");
//        Student[] students = new Student[2];
//        Scanner sc = new Scanner(System.in);
//        int count = 0;
//        int choice;
//        int index=0;
//
//        do {
//            System.out.println("\n--- Student Management System ---");
//            System.out.println("1. Register new student");
//            System.out.println("2. Show details");
//            System.out.println("3 Search Student");
//            System.out.println("-1. Exit");
//            System.out.print("Enter your choice: ");
//            choice = sc.nextInt();
//
//            switch (choice) {
//                case 1:
//                        if(index<=students.length) {
//                        	students[index]=new Student(1,"Anuj",99.9f);
//                        	index++;
//                            System.out.println("Student registered successfully!");
//                        }
//                        else {
//                        	System.err.println("limit Exceeded");
//                        }
//                        
//              
//                    break;
//
//                case 2:
//                    System.out.println("--- Registered Students ---");
//                    
//                    for(Student stu: students) {
//                    	if(stu!=null) {
//                    		System.out.println(stu);
//                    	}
//                    }
//                    
//                    break;
//                case 3:
//                	System.out.println("enter roll number");
//                	int r=sc.nextInt();
//                	
//                	 boolean found = false;
//                	 // search student in an array;
//                	for(Student foundSudent:students) {
//                		if(foundSudent!=null) {
//                			// if student roll from array is eq to accept 
//                			if(foundSudent.getRollNumber()==r) {
//                				System.out.println(foundSudent);
//                				found = true;
//                				break;
//                			}
//                		}
//                	}
//                	
//                	if (!found) {
//                		//Generate user define exception ; 
//                        try {
//                        	StudentNotFoundException e=new StudentNotFoundException("Student with roll number "+ r +" not found!");
//                            throw e;
//                        } catch (StudentNotFoundException e) {
//                            System.out.println(e.getMessage());
//                        }
//                    }
//                    break;
//
//                case -1:
//                    System.out.println("Existing...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice! Try again.");
//            }
//
//        } while (choice != -1);
//        sc.close();
    	
    	
    	
    	
//    	 using ArrayList
    	System.out.println("----------------------");
      List<Student> students = new ArrayList<Student>();
      StudentDaoImpl dao =new StudentDaoImpl();
      Scanner sc = new Scanner(System.in);
      
      int choice;
      do {
          System.out.println("\n--- Student Management System ---");
          System.out.println("1. Register new student");
          System.out.println("2. Show details");
          System.out.println("3 Search Student");
          System.out.println("4.Delete Student details");
          System.out.println("5. Sort Students by marks");
          System.out.println("6. Sort student by name ");
          System.out.println("7 marks greater then 90");
          System.out.println("8 Student name marks greater than 90");
          
          System.out.println("-1. Exit");
          System.out.print("Enter your choice: ");
          choice = sc.nextInt();

          switch (choice) {
              case 1:
            	 
                sc.nextLine();
                System.out.print("Enter Student Name:");
                String name = sc.nextLine();
                
                System.out.print("Enter Student Marks:");
                int Marks = sc.nextInt();
                List<String> subjects=new ArrayList<String>();
                subjects.add("java");
                subjects.add("Spring");
            	Student s=new Student(name,Marks,subjects);
                dao.save(s);
                
                  break;

              case 2:
                  System.out.println("--- Registered Students ---");
                  
                  for(Student stu: dao.findAll()) {
                  	if(stu!=null) {
                  		System.out.println(stu);
                  	}
                  }
                  
                  break;
              case 3:
              	System.out.println("enter roll number");
              	int r=sc.nextInt();
              	
			try {
				Student searchStudent=dao.findOne(r);
				System.out.println(searchStudent);
			} catch (StudentNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
                  break;
              case 4:
            	    System.out.print("Enter roll number to delete: ");
            	    int rollToDelete = sc.nextInt();
            	    try {
            	        dao.DeleteOne(rollToDelete);
            	    } catch (StudentNotFoundException e) {
            	        System.out.println(e.getMessage());
            	    }
            	    break;

              case 5:
            	  Collections.sort(students);
            	  for(Student stu: students) {
                    	if(stu!=null) {
                    		System.out.println(stu);
                    	}
                    }
            	  
            	  break;
            	  		
              case 6:
//            	  Collections.sort(students, new SortByName()); this method is used in jdk 8 seprate classes 
            	  // we use lambda funtion 
            	  Collections.sort(students, (s1,s2)->s1.getName().compareTo(s2.getName()));

            	  for(Student stu: students) {
                  	if(stu!=null) {
                  		System.out.println(stu);
                  	}
                  }
            	  break;
              case 7:
            	 
//	          			Stream<Student> streamCities=students.stream();
//	          			Stream<Student> Filterstream=streamCities.filter(l->l.getMarks()>90);
//	          			List<Student> l1=Filterstream.toList();
//	          			for(Student stu: l1) {
//	          				System.out.println(stu);
//	          			}
            	    Stream<Student> streammarks=students.stream();
        			Stream<Student> Filtermarks=streammarks.filter(l->l.getMarks()>90);

            	  		List<Student> l1=Filtermarks.toList();
	          			l1=students.stream()
	    						.filter(l->l.getMarks()>=90)
	    						.toList();
	          			for(Student stu: l1) {
	          				System.out.println(stu);
	          			}
            	 break;
              case 8:
//            	  	Stream<Student> streammarkss=students.stream();
//      				Stream<Student> Filtermarkss=streammarkss.filter(l->l.getMarks()>90);
//      				Stream<String> FilterNames=Filtermarkss.map(st->st.getName());
//          	  		List<String> topstudentStringName=FilterNames.toList();
//	          			
//	          			for(String stu:topstudentStringName) {
//	          				System.out.println(stu);
//	          			}
            	  
	          		List<String> topstudentStringName=students.stream()
	          		                                          .filter(l->l.getMarks()>90)
	          		                                          .map(st->st.getName())
	          		                                          .toList();
	          		
	          		topstudentStringName.forEach(n->System.out.println(n));
	          			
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
