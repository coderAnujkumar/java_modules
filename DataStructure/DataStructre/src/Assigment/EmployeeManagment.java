package Assigment;

import java.util.Scanner;
import java.util.Stack;


public class EmployeeManagment {
	 Enode root; 
	class Enode {
	    int id;
	    String name;
	    double salary;
	    Enode next;
	   

	    Enode(int id, String name, double salary) {
	        this.id = id;
	        this.name = name;
	        this.salary = salary;
	        this.next = null;
	    }
	
	}
	     void addEmployee(int id, String name, double salary) {
	   		 Enode e=new Enode(id,name,salary);
	   		 e.next=root;
	   		 root=e;
	   		System.out.println("Employee added successfully!");
	    	 
	   	 }
	   	 
	   	 void displayEmployees() {
	   		 Enode e=root;
	   		 while(e!=null) {
	   			 System.out.println("ID"+e.id+"Name"+e.name+"Salary"+e.salary+"");
	   			 e=e.next;
	   		 }
	   		 
	   	 }
	   	 void searchEmployee(int id) {
	   		 	Enode e=root;
		   		if(root==null) {
		   			 System.out.println("Zero Employee ");
		   			 return;
		   		 }
		   		else if(e.next==null && e.id==id) {
		   			System.out.println("ID"+e.id+"Name"+e.name+"Salary"+e.salary+"");
		   		}
		   		 
		   		else {
		   			Enode t=root;
		   			while(t!=null) {
		   				if(t.id==id) {
		   					System.out.println("ID"+t.id+"Name"+t.name+"Salary"+t.salary+"");
		   					return;
		   				}
		   				t=t.next;
		   				
		   				
		   			}
		   			System.out.println("ID"+t.id+"Employe Not Found");
		   		}
		   		
	   	 }
	   	 void updateEmployee(int id, String newName, double newSalary) {
	   		Enode e=root;
	   		if(root==null) {
	   			 System.out.println("Zero Employee ");
	   			 return ;
	   		 }
	   		else if(e.next==null && e.id==id) {
	   			e.id=id;
	   			e.name=newName;
	   			e.salary=newSalary;
	   			System.out.println("Employee Updated Successfully!");
                return;
	   		}
	   		 
	   		else {
	   			Enode t=root;
	   			
	   			while(t!=null) {
	   				if(t.id==id) {
	   					e.id=id;
	   		   			e.name=newName;
	   		   			e.salary=newSalary;
	   		   		System.out.println("Employee Updated Successfully!");
	                return;
	   				}
	   				t=t.next;
	   				
	   			}
	   			System.out.println("Employee with ID " + id + " not found.");
	   		}
	   		 
	   	 }

	   	 void deleteEmployee(int id) {
	   		if(root==null) {
	   			 System.out.println("Zero Employee ");
	   			 return;
	   		 }
	   		 if(root.next==null && root.id==id) {
	   			root=root.next;
	   			System.out.println("Employee " + id + " deleted.");
	            return;
	   		}
	   		 
	   		else {
	   			Enode t=root;
	   			Enode t2=root.next;
	   			while(t2!=null) {
	   				if(t2.id==id) {
	   					t.next=t2.next;
	   				 System.out.println("Employee " + id + " deleted.");
	   				 return;
	   				}
	   				t=t2;
	   				t2=t2.next;
	   				
	   			}
	   		}
	   		System.out.println("Employee with ID " + id + " not found.");
	   	 }
	   
	 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int id;
		String name;
		int Sal;
		EmployeeManagment e=new EmployeeManagment();
        int ch;
        do
        {
            System.out.println("\n\n===== LINKED LIST OPS =====");
            System.out.println("1. addEmployee");
            System.out.println("2. displayEmployees");
            System.out.println("3. searchEmployee");
            System.out.println("4. updateEmployee");
            System.out.println("5. deleteEmployee");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
             ch = sc.nextInt();

            switch(ch)
            {
            case 1:
                System.out.print("Enter Employee Id: ");
                id = sc.nextInt();
                System.out.print("Enter Employee Name: ");
                name = sc.next();
                System.out.print("Enter Employee Salary: ");
                Sal = sc.nextInt();

                e.addEmployee(id, name, Sal);   // ✔ correct call
                break;

                case 2:
                    e.displayEmployees();
                    break;

                case 3:
                	System.out.print("Enter Employee Id: ");
                    int sid = sc.nextInt();
                    e.searchEmployee(sid);
                    break;

                case 4:
                	System.out.print("Enter Employee Id: ");
                    int nid = sc.nextInt();
                    System.out.print("Enter Employee Name: ");
                    String newName = sc.next();
                    System.out.print("Enter Employee Salary: ");
                    int NewSal = sc.nextInt();

                    e.updateEmployee(nid, newName, NewSal); 
                    break;

                case 5:
                	System.out.print("Enter Employee Id: ");
                    int did = sc.nextInt();
                    e.deleteEmployee(did);
                    break;

                case 0:
                    System.out.println("Mission terminated. Exiting… ✨");
                    break;

                default:
                    System.out.println("Invalid choice, boss.");
            }
        }while(ch!=0);
		
		
	}

}
