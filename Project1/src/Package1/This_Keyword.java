package Package1;

public class This_Keyword {
	public void m2(int a, int b)
	{
		System.out.println("Two parameterized method");
	}
	public void m3(int a)
	{
		System.out.println("One parameterized method");
	}
	public void m4()
	{
		System.out.println("Default method");
		
	}
	public void m5(int a, int b, int c, int d)
	{System.out.println("Four parameterized method");
	
	}
	
		public void m1(int a, int b, int c)
		{	System.out.println("three parameterized method");
		this.m4();
	this.m3(2);
		this.m2(1, 2);
		this.m5(1, 2, 3, 4);
		}

	
	public static void main(String[] args) {
		This_Keyword ob= new This_Keyword();
		ob.m1(1,2,3);
	
	
		
	}
}
