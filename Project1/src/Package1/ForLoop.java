package Package1;

import java.util.Scanner;

public class ForLoop {
	public static void main(String[] args) {
		
		Scanner ob= new Scanner(System.in);
		System.out.println("Enter the number for a table to print:");
		int a= ob.nextInt();
		for(int i=1; i<=10; i++)
		{
			
			System.out.println("The table is " +(a*i));
		}
		
		
		ob.close();
	}
}
