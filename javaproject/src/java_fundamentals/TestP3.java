package java_fundamentals;

 class TestP3 {

	 void main() {
		System.out.println("main method started");
		method1();

	}
	 
	 static void method1() {
		 method2();
		 System.out.println("method 1 called");
	 }
	 static void method2()
	 {
		 System.out.println("method 2 called");
	 }
	 {
		 System.out.println("method 3 called");
	 }
	 {
		 System.out.println("method 4 called");
	 }

}
