package Q2;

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

    
    public int getLevel(int key) {
        return getLevelRec(root, key, 1);
    }

    private int getLevelRec(Node root, int key, int level) {
        if (root == null)
            return -1;

        if (root.data == key)
            return level;

        int left = getLevelRec(root.left, key, level + 1);
        if (left != -1)
            return left;

        return getLevelRec(root.right, key, level + 1);
    }
   
}

