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

    // insert node at middle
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

    void display() {
        Node temp = head;
        while (temp.next != null) {
            System.out.println(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println(temp.data + "-->");
    }
}

public class SLL_insertMiddle {
    public static void main(String[] args) {
        SLL ob = new SLL();
        ob.insertMiddle(5, 0);
        ob.display();
    }

}
