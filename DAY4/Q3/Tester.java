package Q3;

public class Tester {
	
	public static int findNthOccurrence(int[] arr, int key, int n) {
	    int count = 0;

	    for (int i = 0; i < arr.length; i++) {
	        if (arr[i] == key) {
	            count++;
	            if (count == n) {
	                return i; // index of nth occurrence
	            }
	        }
	    }
	    return -1; // not found
	}
	
	public static void main(String[] args) {
		int[] arr = {4, 2, 4, 5, 4, 2, 4};

	    System.out.println(findNthOccurrence(arr, 4, 3)); // Output: 4
	}

}
