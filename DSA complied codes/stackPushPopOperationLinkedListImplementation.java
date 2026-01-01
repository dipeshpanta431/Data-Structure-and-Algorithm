import java.util.Stack;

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

class stack {
    Node top;

    stack() {
        top = null;
    }

    boolean isEmpty() {
        return top == null;
    }

    // Push Operation
    void push(int el) {
        Node abc = new Node(el);
        if (isEmpty()) {
            top = abc;
        } else {
            abc.next = top;
            top = abc;
        }
    }

    // Pop Operation
    void pop() {
        Node temp = top;
        if (isEmpty()) {
            System.out.println("Stack is Empty!");
        } else {
            top = top.next;
            temp.next = null;

        }
    }

    void show() {
        Node temp = top;
        while (temp.next != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println(temp.data + "-->null");
    }
}

public class stackPushPopOperationLinkedListImplementation {
    public static void main(String[] args) {
        stack ob = new stack();
        ob.push(5);
        ob.push(10);
        ob.push(4);
        ob.push(24);
        System.out.println("After Push Operation");
        ob.show();
        System.out.println("After Pop Operation");
        ob.pop();
        ob.show();
    }

}
