package example.linkelist;

import java.util.Scanner;

import example.queue.queueexample;

public class LinkListMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LinkedListLinear list = new LinkedListLinear();
        int ch;
        do
        {
            System.out.println("\n\n===== LINKED LIST OPS =====");
            System.out.println("1. Insert Left");
            System.out.println("2. Delete Left");
            System.out.println("3. Insert Right");
            System.out.println("4. Delete Right");
            System.out.println("5. Print List");
            System.out.println("6. Search Element");
            System.out.println("7. Insert After");
            System.out.println("8. Delete Element");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
             ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    System.out.print("Enter element: ");
                    list.insert_left(sc.nextInt());
                    break;

                case 2:
                    list.delete_left();
                    break;

                case 3:
                    System.out.print("Enter element: ");
                    list.insert_right(sc.nextInt());
                    break;

                case 4:
                    list.Delete_right();
                    break;

                case 5:
                    list.print_list();
                    break;

                case 6:
                    System.out.print("Enter key: ");
                    System.out.println(list.searching_list(sc.nextInt()) ? "\nFound" : "\nNot Found");
                    break;

                case 7:
                    System.out.print("Enter reference element: ");
                    int ref = sc.nextInt();
                    System.out.print("Enter new element: ");
                    int newel = sc.nextInt();
                    list.insert_after(ref, newel);
                    break;

                case 8:
                    System.out.print("Enter element to delete: ");
                    list.delete_inbetween(sc.nextInt());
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


