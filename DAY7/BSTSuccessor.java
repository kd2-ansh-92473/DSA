package Assignment07;

public class BSTSuccessor {
    static class Node {
        int val;
        Node left, right;
        Node(int v) { val = v; }
    }

    static Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.val) root.left = insert(root.left, key);
        else if (key > root.val) root.right = insert(root.right, key);
        return root;
    }

    static Node successor(Node root, int key) {
        Node curr = root;
        Node succ = null;

        while (curr != null) {
            if (key < curr.val) {
                succ = curr;
                curr = curr.left;
            } else if (key > curr.val) {
                curr = curr.right;
            } else {
                if (curr.right != null) {
                    Node temp = curr.right;
                    while (temp.left != null) temp = temp.left;
                    return temp;
                }
                return succ;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Node root = null;
        int[] arr = {50, 30, 70, 20, 40, 60, 80};
        for (int x : arr) root = insert(root, x);

        int key = 70;
        Node s = successor(root, key);

        if (s != null) 
            System.out.println("Successor of " + key + " is: " + s.val);
        else 
            System.out.println("No successor found for " + key);
    }
}
