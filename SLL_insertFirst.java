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

class SLL {
    Node head, tail;

    SLL() {
        head = tail = null;
    }

    boolean isEmpty() {
        return tail == null;
    }

    // insert node at the beginning
    void insertFirst(int el) {
        Node xyz = new Node(el);
        if (isEmpty()) {
            head = tail = xyz;
        } else {
            xyz.next = head;
            head = xyz;
        }
    }

    // insert a node at the last
    void insertLast(int el) {
        Node xyz = new Node(el);
        Node temp = tail;
        if (isEmpty()) {
            head = tail = xyz;
        } else {
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = xyz;
            xyz.next = null;

        }
    }

    // insert node at any position
    void insertMiddle(int el, int n) {
        Node xyz = new Node(el);
        Node temp = head;
        int count = 1;
        int position = n;
        if (isEmpty()) {
            head = tail = xyz;

        } else {
            while (count < position - 1) {
                temp = temp.next;
                count++;
            }
            Node A = temp.next;
            temp.next = xyz;
            xyz.next = A;
        }
    }

    // delete first node
    void deleteFirst() {
        Node temp = head;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            temp.next = null;
        }
    }

    void display() {
        Node temp = head;
        while (temp.next != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println(temp.data + "-->null");

    }
}

public class SLL_insertFirst {

    public static void main(String[] args) {
        SLL ob = new SLL();
        ob.insertFirst(5);
        ob.insertFirst(4);
        ob.insertFirst(3);
        ob.insertFirst(2);
        ob.insertFirst(1);
        ob.insertFirst(0);
        ob.insertLast(6);
        ob.insertMiddle(15, 6);
        ob.display();
        ob.deleteFirst();
        ob.display();
    }
}
