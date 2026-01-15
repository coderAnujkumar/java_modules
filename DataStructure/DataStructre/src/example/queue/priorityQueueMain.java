package example.queue;


import java.util.Scanner;

public class priorityQueueMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue obj=new PriorityQueue();
        Scanner in=new Scanner(System.in);
        System.out.println("Enter size of queue:");
        int size=in.nextInt();
        int choice=0;
        obj.create_queue(size);
        do
        {
            System.out.print("\nQueue Menu");
            System.out.print("\n----------");
            System.out.print("\n1.Enqueue");
            System.out.print("\n2.Dequeue");
            System.out.print("\n3.Print");
            System.out.print("\n0.Exit");
            System.out.print("\n:");
            choice=in.nextInt();
            switch (choice) {
                case 1:
                    if (!obj.is_full())//not full
                    {
                        System.out.print("\nEnter Data:");
                        int data=in.nextInt();
                        obj.enqueue(data);
                        System.out.print("\n"+data+" enqueued");
                    }
                    else
                        System.out.print("\nQueue Full");
                    break;
                case 2:
                    if (!obj.is_empty())//not empty
                    {
                        System.out.print("\n"+obj.dequeue()+" is dequeued");
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
                case 3:
                    if (!obj.is_empty())//not empty
                    {
                        System.out.print("\nQueue has:\n");
                        obj.print_queue();
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
                case 0:
                    System.out.print("\n Thanks for using the code..amar.career");
                    break;
                default:
                    System.out.print("\nWrong Choice given.");
                    break;

            }
        }while(choice!=0);

	}

}
