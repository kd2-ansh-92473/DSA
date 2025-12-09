package Q4;

import java.util.HashMap;

public class Tester {
	
	public static int mode(int[] arr) {
	    HashMap<Integer, Integer> freq = new HashMap<>();

	    for (int x : arr) {
	        freq.put(x, freq.getOrDefault(x, 0) + 1);
	    }

	    int mode = arr[0];
	    int maxCount = 0;

	    for (int key : freq.keySet()) {
	        if (freq.get(key) > maxCount) {
	            maxCount = freq.get(key);
	            mode = key;
	        }
	    }

	    return mode;
	}
	public static void main(String[] args) {
		int[] arr = {4, 2, 4, 5, 4, 2, 4};

		System.out.println("Mode = " + mode(arr)); 
	}
}
