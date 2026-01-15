package example.linkelist;

import java.util.Scanner;

import example.queue.queueexample;

public class MainQueueUsingLinkList {

	Node tos;//single data member
	int maxSize,Queue[];
	Node front;
	Node rear;
    //insert_left:push
    void Enqueue(int data)
    {
        Node n=new Node(data);//created node
        if(front==null)//not assigned till now
            front=rear=n;
        else
        {
            n.next=rear;//1:   2100
            rear=n;//2 root=3400
        }
    }
    void dequeue()
    {
        if(front==null)//not assigned till now
            System.out.print("\nQueue Empty");
        else
        {
            Node t=front;//1
            
            if(front==rear)
            	front=rear=null;
            front=front.next;//2
            System.out.println(t.data+" dequeue");
        }
    }
    void peek()
    {
        if(front==null)//not assigned till now
            System.out.print("\nQueue Empty");
        else
        {
            System.out.println(rear.data+" @ Peek");
        }
    }
   
    void print_queue()
    {
        if(front==null)//not assigned till now
            System.out.print("\nQueue Empty");
        else
        {
            Node t;
            t = front;//1
            while (t != null)//2
            {
                System.out.print("|" + t.data + "|-");
                t = t.next;
            }
        }
    }

    
	public static void main(String[] args) {
		MainQueueUsingLinkList obj=new MainQueueUsingLinkList();
        Scanner in=new Scanner(System.in);
        int choice=0;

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
                        System.out.print("\nEnter Data:");
                        int data=in.nextInt();
                        obj.Enqueue(data);
                        System.out.print("\n"+data+" enqueued");
                    break;
                case 2:
                   obj.dequeue();
                    break;
                case 3:
                  obj.print_queue();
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
