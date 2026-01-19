package Week2_Stack;

public class Stack_ {
    int arr[];
    int top = -1;
    int size;

    public Stack_(int n) {
        arr = new int[n];
        this.size = n;
    }
    public void push(int ele) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        arr[top] = ele;
    }
    public void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }
        top--;
    }
    public int peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return 0;
        }
        return arr[top];
    }
    public boolean isEmpty() {
        if (top == -1) {
            return true;
        }
        return false;
    }
    public void display() {
        int ind = top;
        while (ind > -1) {
            System.out.println(arr[ind--]);
        }
    }
}
