package Package1;

import java.util.Scanner;

public class ElseIfLadder {
	public static void main(String[] args) {
		System.out.println("Please enter the marks:");
		Scanner s= new Scanner(System.in); //Scanner class is used to give the input
		int marks= s.nextInt();

	if ((marks>=0) && (marks<35)) {
	System.out.println("The student is 'failed' "+marks);
	}
	else if ((marks>35) && (marks<60))
	{
		System.out.println("The student is 'passed' "+marks);
	}
	else if ((marks>60) && (marks<80))
	{
		System.out.println("The student has scored 'first division' "+marks);
	}
	else if ((marks>80) && (marks<=100))
	{
		System.out.println("The student has scored 'distinction' "+marks);
	}
	else {
		System.out.println("Please enter a valid input"); // if we enter a number other than between 022 and 100
	}
	s.close();
}}

