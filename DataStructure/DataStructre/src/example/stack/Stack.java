package example.stack;

import java.util.Scanner;

public class Stack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack_example st = new Stack_example();  

        System.out.println("Enter size that you want for stack:");
        int size = sc.nextInt();
        st.create_stack(size);
        System.out.println("Stack created successfully!");

        int choice; 

        do {
            System.out.println("\nStack Menu");
            System.out.println("1. For push");
            System.out.println("2. For isFull");
            System.out.println("3. For Pop");
            System.out.println("4. For Peek");
            System.out.println("5. For isEmpty");
            System.out.println("6 For Print");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt(); 

            switch(choice) {

            case 1:
                if (!st.is_full()) {
                    System.out.println("Enter data to push:");
                    int data = sc.nextInt();
                    st.push(data);
                    System.out.println("Data pushed successfully!");
                } else {
                    System.out.println("Stack is Full");
                }
                break;

            case 2:
                if (st.is_full()) {
                    System.out.println("Stack is Full");
                } else {
                    System.out.println("Stack is Not Full");
                }
                break;

            case 3:
                if (st.is_empty()) {
                    System.out.println("Stack is Empty! Cannot pop.");
                } else {
                    System.out.println("Popped: " + st.pop());
                }
                break;

            case 4:
                if (st.is_empty()) {
                    System.out.println("Stack is Empty! Nothing to peek.");
                } else {
                    System.out.println("Top element = " + st.peek());
                }
                break;

            case 5:
                if (st.is_empty()) {
                    System.out.println("Stack is Empty");
                } else {
                    System.out.println("Stack is Not Empty");
                }
                break;
            case 6:
            	if(!st.is_empty()) {
            		System.out.println("\n stack element");
            		st.print_stack();
            	}
            	else {
            		System.out.println("stack is Empty");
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
