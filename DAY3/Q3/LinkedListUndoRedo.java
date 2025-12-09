package Q3;

import java.util.*;

class LinkedListUndo {
    class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    Node head = null;

    // Convert current list to snapshot string
    String snapshot() {
        StringBuilder sb = new StringBuilder();
        Node t = head;
        while (t != null) {
            sb.append(t.data).append(" ");
            t = t.next;
        }
        return sb.toString();
    }

    // Load list from snapshot
    void load(String snap) {
        head = null;
        if (snap.trim().isEmpty()) return;
        for (String s : snap.split(" ")) {
            insertEnd(Integer.parseInt(s));
        }
    }

    void insertEnd(int x) {
        Node n = new Node(x);
        if (head == null) {
            head = n;
            return;
        }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    void deleteEnd() {
        if (head == null) return;
        if (head.next == null) {
            head = null;
            return;
        }
        Node t = head;
        while (t.next.next != null) t = t.next;
        t.next = null;
    }

    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }
}

