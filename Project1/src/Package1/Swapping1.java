package Package1;

import java.util.Scanner;

public class Swapping1 {
	//Swapping without using the third variable
		public static void main(String[] args) {
			Scanner ob= new Scanner(System.in);
			System.out.println("Enter the first number:");
			int a=ob.nextInt();
			System.out.println("Enter the first number:");
	     	int b=ob.nextInt();
			System.out.println("Before swapping: a = " + a + ", b = " + b);
			a=a+b;
			b=a-b;
			a=a-b;
	System.out.println("After swapping: a = " + a+ ", b = " + b);
	ob.close();
	}
	//In this code, `a` and `b` are swapped without using a third variable by performing addition and subtraction operations. The value of `a` is added to `b`, and the result is assigned back to `a`. Then, the value of `b` is subtracted from `a` and assigned to `b`. Finally, the original value of `a` (which is now stored in `b`) is subtracted from the new value of `a` to get the original value of `b`, and it's assigned to `a`.

	//This effectively swaps the values of `a` and `b` without using a third variable.
}
