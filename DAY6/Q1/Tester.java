package Q1;

public class Tester {

public static void main(String[] args) {
		
		BST bst = new BST();

        bst.addRecursive(8);
        bst.addRecursive(10);
        bst.addRecursive(12);
        bst.addRecursive(6);
        
        
        System.out.println("Search 14 : " + bst.searchRecursive(14));
        
        bst.deleteRecursive(8);
        

	}

}
