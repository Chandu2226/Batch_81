package java_fundamentals;


public class TestP1 {

	static  void method1() {
		
		System.out.println("method 1 called");
	
	}
	
	static void method2() {
		System.out.println("method 2 created");
	}
	void main() {
		System.out.println("main method started");
        method1();
        method2();
        method3();
        method4();
	}
	
	void method3()
	{
		System.out.println("method 3 created");
	}
	
	void method4()
	{
		System.out.println("method 4 created");
	}

}
