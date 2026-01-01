
class Stack {
    int arr[];
    int top;
    int Size;

    Stack(int size) {
        arr = new int[size];
        Size = size;
        top = -1;
    }

    void push(int el) {
        if (top == Size - 1) {
            System.out.println("Stack overflow!!!");
        } else {
            top = top + 1;
            arr[top] = el;
            System.out.println("Pushed into stack:" + el);
        }
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow!!!");

        } else {
            int el = arr[top];
            top = top - 1;
            System.out.println("Poped from stack:" + el);

        }
    }

    void show() {
        System.out.println("Elements of stack:");
        for (int a : arr) {
            System.out.print(a + " ");
        }
    }

}

public class stackPushPopOperationArrayImplementation {
    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(2);
        stack.push(4);
        stack.push(6);
        stack.push(10);
        stack.push(12);
        stack.push(16);

        stack.show();
        System.out.println();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();

    }

}
