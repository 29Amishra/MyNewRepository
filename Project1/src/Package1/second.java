package Package1;

public class second extends first {
	public void n1(int a)
{
		super.m2(1, 2);
		super.m();
		super.m1(1);
		super.m3(1, 2, 3);
	System.out.println("Child One parameterized method");
	this.n();
	this.n2(1, 2);
	this.n3(1, 2, 3);
}
	
	public void n()
	{
		System.out.println("Child Default method");
		
	}
	
	public void n2(int a, int b)
	{
		System.out.println(" Child Two parameterized method");
	}
	
	public void n3(int a, int b, int c)
		{
		System.out.println("Child three parameterized method");
		

}
	public static void main(String[] args) {
		second ob= new second();
				ob.n1(1);
		
	}
}
