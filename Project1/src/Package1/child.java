package Package1;

public class child extends father {
	public child(int a, int b) {
		super(1);
		System.out.println("Child two Parameterized Constructor");
		
	}
	public child() {
		this(1,2);
		System.out.println("Child default Constructor");
		
	}
	public child(int a) {
		this();
		System.out.println("Child one Parameterized Constructor");
		}
	
	
	public child(int a, int b, int c) {
		this(1);
		System.out.println("Child three Parameterized Constructor");
		
	}
	public static void main(String[] args) {
		child ob= new child(1,2,3);
		
		
	}
}
