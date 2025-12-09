package Q2;

public class Tester {
	
	public static int fib(int n) {
	    if (n == 0) return 0;   // first term
	    if (n == 1) return 1;   // second term
	    return fib(n - 1) + fib(n - 2);
	}
	
	public static void main(String[] args) {
		int n = 7;  
	    System.out.println("Fibonacci term: " + fib(n));
	}

}
