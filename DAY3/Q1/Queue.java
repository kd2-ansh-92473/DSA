package Q1;


public class Queue {
	
    class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    Node front = null, rear = null;

    void enqueue(int x) {
        Node n = new Node(x);
        if (rear == null) {
            front = rear = n;
        } else {
            rear.next = n;
            rear = n;
        }
    }

    int dequeue() {
        if (front == null) return -1;
        int val = front.data;
        front = front.next;
        if (front == null) rear = null;
        return val;
    }

    boolean isEmpty() {
        return front == null;
    }
}



