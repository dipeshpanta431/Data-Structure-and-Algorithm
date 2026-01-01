class Node {
    int data;
    Node next;

    Node() {
        next = null;
    }

    Node(int el) {
        data = el;
        next = null;
    }

    Node(int el, Node n) {
        data = el;
        next = n;
    }
}

class queue {
    Node front, rear;

    queue() {
        front = rear = null;
    }

    queue(int el) {
        Node abc = new Node(el);
        Node temp = front;
        if (front == null) {
            front = rear = abc;
        } else {
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = abc;
            rear = abc;

        }
    }
}

public class queueEnqueueDequeueOperationLinekedListImplementation {

}
