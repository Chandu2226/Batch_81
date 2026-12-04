package java_fundamentals;

public class TestP2 {

	static {
		System.out.println("method 1 called");
	}
	
	static {
		System.out.println("method 2 called");
	}
	void main() {
		System.out.println("main method started");

	}
	
	{
		System.out.println("method 3 called");
	}
	{
		System.out.println("method 4 called");
	}

}
