package Package1;

public class Fibonacci {
	 public static void main(String[] args) {
	        int n = 15; // Number of terms in the series
	        int firstTerm = 0, secondTerm = 1;
	        
	        System.out.println("Fibonacci Series up to " + n + " terms:");
	        
	        for (int i = 1; i <= n; i++) {
	            System.out.print(firstTerm + " ");


	            int nextTerm = firstTerm + secondTerm;
	            firstTerm = secondTerm;
	            secondTerm = nextTerm;
	        }
	    }
//On each iteration, we are assigning second term to the first term and assigning the sum of last two terms to the second term


}
