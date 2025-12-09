package Q1;

public class BST {

    static class Node {
        private int data;
        private Node left;
        private Node right;

        public Node(int value) {
            data = value;
            left = right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    
    public void addRecursive(int value) {
        root = addRec(root, value);
    }

    private Node addRec(Node root, int value) {
        if (root == null)
            return new Node(value);

        if (value < root.data)
            root.left = addRec(root.left, value);
        else if (value > root.data)
            root.right = addRec(root.right, value);

        return root;
    }

    public boolean searchRecursive(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(Node root, int key) {
        if (root == null)
            return false;

        if (key == root.data)
            return true;

        if (key < root.data)
            return searchRec(root.left, key);
        else
            return searchRec(root.right, key);
    }

   
    public void deleteRecursive(int key) {
        root = deleteRec(root, key);
    }

    private Node deleteRec(Node root, int key) {
        if (root == null)
            return null;

        
        if (key < root.data)
            root.left = deleteRec(root.left, key);

        else if (key > root.data)
            root.right = deleteRec(root.right, key);

        else { 

            // Case 1: no child
            if (root.left == null && root.right == null)
                return null;

            // Case 2: one child
            if (root.left == null)
                return root.right;

            if (root.right == null)
                return root.left;

            // Case 3: two children
            Node succ = getSuccessor(root.right);
            root.data = succ.data; 
            root.right = deleteRec(root.right, succ.data);
        }

        return root;
    }

    private Node getSuccessor(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }
    
    
  
    


}

