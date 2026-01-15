package example.queue;

public class queueexample {
	int maxSize,Queue[];
	int front;
	int rear;
//    Enqueue:Entry on Queue
    void Enqueue(int data){
        ++rear;
        Queue[rear]=data;
        //Queue[++rear]=data;
    }
    boolean is_full(){
        if(rear==maxSize-1){
            return true;
        }
        else{
            return false;
        }
       // return (rear==maxSize -1);
    }
    int dequeue(){
        //int temp=Queue[front];
        //front++; //reducexs
        //return(temp);
        return Queue[front++];
    }
    
    boolean is_empty(){
        if(front>rear){
            return true;
        }
        else{
            return false;
        }
       // return (front>rear);
    }
    void print_stack(){
        //print Queue in Fifo manner from bottom to top;
        for(int i=front;i<=rear;i++){
            System.out.print(Queue[i]+",");
        }
    }

}
