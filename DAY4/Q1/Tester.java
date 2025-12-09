package Q1;

public class Tester {
	
	public static void printBinary(int n) {
	    if (n == 0) {
	        return;
	    }
	    printBinary(n / 2);     
	    System.out.print(n % 2); 
	}

	public static void main(String[] args) {
		int number = 13;
	    if (number == 0)
	        System.out.print(0);
	    else
	        printBinary(number);

	}

}
