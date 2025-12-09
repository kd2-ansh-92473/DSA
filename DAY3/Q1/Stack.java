package Q1;
	
public class Stack {
    class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    Node top = null;

    void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
    }

    int pop() {
        if (top == null) return -1;
        int val = top.data;
        top = top.next;
        return val;
    }

    int peek() {
        return top == null ? -1 : top.data;
    }

    boolean isEmpty() {
        return top == null;
    }
}



