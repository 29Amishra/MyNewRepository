package Package1;

import java.util.Scanner;

public class SwitchCase {
public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in); //Scanner class is used to give the input
		System.out.println("Please enter the value of a:");
     	int a= s.nextInt();
		System.out.println("Please enter the value of b:");
        int b= s.nextInt();
		System.out.println("Please choose the operator");
		int op= s.nextInt();
		int result;
switch (op) {
case 1:
	result= a+b;
	System.out.println("The result is summation:"+result);
	break;
case 2:
	result= a-b;
	System.out.println("The result is substraction:"+result);
	 break;
case 3:
	result= a*b;
	System.out.println("The result is mutiplication:"+result);
	 break;
case 4:
	result= a/b;
	System.out.println("The result is division:"+result);
	 break;
default:
	System.out.println("Please enter the correct operator");
	break;

}
s.close();
}
}
