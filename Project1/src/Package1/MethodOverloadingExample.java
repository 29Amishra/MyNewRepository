package Package1;

public class MethodOverloadingExample {
	public void sum(int a, int b)
{ int c;
c=a+b;
System.out.println("The sum of first method is: "+c);
	}
public void sum(int a, int b, int c) // here we can also change the data-type as well but 
//if we keep both the variables of same data type then we must increase the number of input variable here
//as we know that in case of method overloading, method input parameters are always different. 
{ int d;
d=a+b+c;
System.out.println("The sum of first method is: "+d);
// here we can also change the return type as well as we know that in case of method overloading
//method output parameters can be or can't be same.
	}
public static void main(String[] args) {
	MethodOverloadingExample object= new MethodOverloadingExample();
	object.sum(10, 110); // here we can call either one or both the methods
	//Since we are calling the method at the compile time, it is also known as compile time polymorphism.
		object.sum(10, 100, 1000);	
}

}
