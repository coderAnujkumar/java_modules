package example.queue;

public class   PriorityQueue//used in RTOS for preemptive based interrupt handling
{
    int front,rear,MaxSize,queue[];
    void create_queue(int size)
    {
        MaxSize=size;
        rear=-1;//init as stack starts from 0th index(Array)
        front=0;
        queue=new int[MaxSize];
    }
    //Enqueue:Entry on queue
    //in this rear+1 and then new entry taken
    void enqueue(int data)
    {
        queue[++rear]=data;
        for(int i=front;i<rear;i++)
        {
            for(int j=front;j<rear;j++)
            {
                if(queue[j]<queue[j+1])//ASC    < //DEC
                {
                    int temp=queue[j];queue[j]=queue[j+1];queue[j+1]=temp;
                }
            }
        }
    }
    //is_full:
    // if rear==MaxSize-1 then full
    boolean is_full()
    {
        return(rear==MaxSize-1);
    }
    //dequeue:
    // Remove and returns element from front
    // in this front+1 on every dequeue
    int dequeue()
    {
        return(queue[front++]);
    }

    //is_empty
    //front>rear then empty
    boolean is_empty()
    {
        return(front>rear);
    }

    void print_queue()
    //print queue in FIFO manner means from front to rear
    {
        for(int i=front;i<=rear;i++)
            System.out.print(queue[i]+" ,");
    }
}
