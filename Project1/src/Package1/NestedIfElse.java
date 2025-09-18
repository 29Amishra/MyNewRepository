package Package1;

import java.util.Scanner;

public class NestedIfElse {
	public static void main(String[] args) {
		System.out.println("Please enter the value:");
		Scanner s= new Scanner(System.in); //Scanner class is used to give the input
		int a= s.nextInt();
		if(a>0)
		{
			if (a%2==0) {
				System.out.println("The number is even number: "+a); // the two inner if- else statements are inner coditions
			}
			else
			{
				System.out.println("The number is odd number: "+a);
				}
		
		}
		else {
			System.out.println("please enter a valid number");
// the entered number must be a positive whole number to defined as odd or even
		}
	s.close();
	}
}
