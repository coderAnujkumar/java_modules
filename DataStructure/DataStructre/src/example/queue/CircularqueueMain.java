package example.queue;

import java.util.Scanner;

public class CircularqueueMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		circularQueue st = new circularQueue();  

	        System.out.println("Enter size that you want for Queue:");
	        int size = sc.nextInt();
	        st.create_stack(size);
	        System.out.println("Stack created successfully!");

	        int choice; 

	        do {
	            System.out.println("\nQueue Menu");
	            System.out.println("1. For Enqueue");
	            System.out.println("2. For isFull");
	            System.out.println("3. For Dequeue");
	            System.out.println("4. For isEmpty");
	            System.out.println("5 For Print");
	            System.out.println("0. Exit");
	            System.out.print("Enter choice: ");

	            choice = sc.nextInt(); 

	            switch(choice) {

	            case 1:
	                if (!st.is_full()) {
	                    System.out.println("Enter data to push:");
	                    int data = sc.nextInt();
	                    st.Enqueue(data);
	                    System.out.println("Data pushed successfully!");
	                } else {
	                    System.out.println("Cirular Queue is Full");
	                }
	                break;

	            case 2:
	                if (st.is_full()) {
	                    System.out.println("Cirular Queue is Full");
	                } else {
	                    System.out.println("Cirular Queue is Not Full");
	                }
	                break;

	            case 3:
	                if (st.is_empty()) {
	                    System.out.println("Cirular Queue is Empty! Cannot pop.");
	                } else {
	                    System.out.println("Cirular Popped: " + st.dequeue());
	                }
	                break;
	            case 4:
	                if (st.is_empty()) {
	                    System.out.println("Cirular Queue is Empty");
	                } else {
	                    System.out.println("Cirular Queue is Not Empty");
	                }
	                break;
	            case 5:
	            	if(!st.is_empty()) {
	            		System.out.println("\n Cirular Queue element");
	            		st.print_stack();
	            	}
	            	else {
	            		System.out.println("Cirular Queue is Empty");
	            	}
	            	break;

	            case 0:
	                System.out.println("Bye Bye heavey coder program...");
	                break;

	            default:
	                System.out.println("Invalid choice!");
	            }

	        } while (choice != 0); 

	}

}
