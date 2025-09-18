package Package1;

import java.util.Scanner;

public class Scanner1 {
	public int sum(int a, int b)

	{ int c= a+b ;
	return c;
	}
		public int sub(int a, int b)
		{int c= a-b;
		return c;
		}
		public int multiply(int a, int b)
		{	int c= a*b;
		return c;
		}
		public int divide(int a, int b)
		{ int c= a/b;
		return c;
			
		}
		public static void main(String[] args) {
			Scanner1 s= new Scanner1();
			Scanner ob= new Scanner(System.in);
			{
		System.out.println("Enter the value of x1:");
		int x1= ob.nextInt();
		System.out.println("Enter the value of x2:");
		int x2= ob.nextInt();
		int multiresult= s.multiply(x1, x2);
		System.out.println("Enter the value of x3:");
		int x3= ob.nextInt();
		int sumresult= s.sum(multiresult, x3);
		System.out.println("Enter the value of x4:");
		int x4= ob.nextInt();
		int subresult= s.sub(sumresult, x4);
		System.out.println("Enter the value of x5:");
		int x5= ob.nextInt();
		int sumresult1= s.sum(subresult, x5);
		System.out.println("Enter the value of x6:");
		int x6= ob.nextInt();
		int result= s.divide(sumresult1, x6);
	System.out.println("the final result is:"+result);
	ob.close();
	}}
}
