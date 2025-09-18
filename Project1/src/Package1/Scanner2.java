package Package1;

import java.util.Scanner;

public class Scanner2 {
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
			Scanner2 s= new Scanner2();
			Scanner ob= new Scanner(System.in);
			{
		System.out.println("Enter the value of x1:");
		int x1= ob.nextInt();
		System.out.println("Enter the value of x2:");
		int x2= ob.nextInt();
		int subresult= s.sub(x1, x2);
		System.out.println("Enter the value of x3:");
		int x3= ob.nextInt();
		int sumresult= s.sum(subresult, x3);
		System.out.println("Enter the value of x4:");
		int x4= ob.nextInt();
		int multiresult= s.multiply(sumresult, x4);
		System.out.println("Enter the value of x5:");
		int x5= ob.nextInt();
		int subresult1= s.sub(multiresult, x5);
		System.out.println("Enter the value of x6:");
		int x6= ob.nextInt();
		int result= s.divide(subresult1, x6);
	System.out.println("the final result is:"+result);
	ob.close();
	}}
}
