package Package1;

import java.util.Scanner;

public class Factorial {
	public static void main(String[] args) {
		
	
 	int fact=1;
	Scanner ob= new Scanner(System.in);
	System.out.println("Enter the number to print the factorial:");
	int a= ob.nextInt();



if (a<0)
{
	System.out.println("Factorial of a negative number is not defined");
}

else 
{
	for(int i=1; i<=a; i++) {
		fact= fact*i;
	}
	System.out.println("The factorial of the number is :"+fact);
}
ob.close();
}
}
