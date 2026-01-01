class queue {
    int arr[];
    int size;
    int rare, front;

    queue(int s) {
        size = s;
        arr = new int[size];
        front = 0;
        rare = -1;
    }

    // Enqueue operation
    void enqueue(int el) {
        if (rare == size - 1) {
            System.out.println("Queue Overflow!");
        } else {
            rare = rare + 1;
            arr[rare] = el;
            System.out.println("Enqueue into queue " + el);
        }
    }

    // Dequeue operation
    void dequeue() {
        if (front > rare)
            System.out.println("Queue Empty");

        else {
            int el = arr[front];
            front = front + 1;
            System.out.println("Dequeued from queue " + el);
        }

    }

    void show() {
        System.out.println("Elements of queue:");
        for (int a: arr)
        {
            System.out.print(a+" ");
        }
        
        }
    }



public class queueEnqueDequeOperationArrayImplementation {
    public static void main(String[] args) {
        queue ob = new queue(5);
        ob.enqueue(2);
        ob.enqueue(4);
        ob.enqueue(6);
        ob.enqueue(8);
        ob.show();
        ob.dequeue();
        ob.dequeue();
        ob.dequeue();
        ob.show();
    }
}
