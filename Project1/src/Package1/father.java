package Package1;

public class father {
	public father(int a, int b, int c) {

		System.out.println("Parent three Parameterized Constructor");
		
	}
	public father() {
	this(1,2,3);

	System.out.println("Parent default Constructor");
	}

	public father(int a, int b) {
	this();

	System.out.println("Parent two Parameterized Constructor");

	}

	public father(int a) {
	this(7,8);
	System.out.println("Parent one Parameterized Constructor");

	}
}
