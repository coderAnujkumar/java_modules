package example.queue;

public class circularQueue {
    int maxSize, Queue[];
    int front;
    int rear;
    int count = 0;

    void create_stack(int size) {
        maxSize = size;
        front = 0;
        rear = -1;
        Queue = new int[maxSize];
    }

    void Enqueue(int data) {
        if (is_full()) {
            System.out.println("Queue is full!");
            return;
        }
        
        rear = (rear + 1) % maxSize;
        Queue[rear] = data;
        count++;
    }

    boolean is_full() {
        return count == maxSize;
    }

    int dequeue() {
        if (is_empty()) {
            System.out.println("Queue is empty!");
            return -1;
        }

        int temp = Queue[front];
        front = (front + 1) % maxSize;
        count--;
        return temp;
    }

    boolean is_empty() {
        return count == 0;
    }

    void print_stack() {
        if (is_empty()) {
            System.out.println("Queue is empty!");
            return;
        }

        int i = front;
        int c = 0;

        while (c < count) {
            System.out.print(Queue[i] + " ");
            i = (i + 1) % maxSize;
            c++;
        }
        System.out.println();
    }
}
