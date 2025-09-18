package Package1;

public class MethodOverridingExample2 extends MethodOverridingExample1{
public void arithmetic(int a, int b) // second possibility of method overriding
//here method name, method input and output parameters are always the same
//but method body is sane
//so we inherited the method but changed its definition(method body)
{
	int r;
	r=a*b;
	System.out.println("The result is "+r);
}
	
	
	public static void main(String[] args) {
		MethodOverridingExample2 ob= new MethodOverridingExample2();
		ob.arithmetic(58, 558); // first possibility of Method overriding
		
	}
}
