package Package1;

import java.util.Scanner;

public class Swapping2 {
	//Swapping using a third variable
	
			public static void main(String[] args) {
				
				Scanner ob= new Scanner(System.in);
				System.out.println("Enter the first number:");
				int a=ob.nextInt();
				System.out.println("Enter the first number:");
		     	int b=ob.nextInt();
				System.out.println("Before swapping: a = " + a + ", b = " + b);
				int c=a;
				a=b;
				b=c;
				System.out.println("After swapping: a = " + a + ", b = " + b);

	ob.close();
	}
}
