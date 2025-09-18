package Package1;

import java.util.Scanner;

public class IfElseCondition {
	public static void main(String[] args) {
		System.out.println("Please enter the value:");
		Scanner s= new Scanner(System.in); //Scanner class is used to give the input
		int a= s.nextInt();
		if(a%2==0) //if statement
		{
			System.out.println("The number entered is the even number");
			
		}
		else {
			System.out.println("The number entered is odd number");
		}
		s.close();
	}
}
