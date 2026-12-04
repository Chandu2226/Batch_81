package java_fundamentals;

public class TestP5 {

	String Name ;
	int roll_num;
	int batch;
	String mobile;
	String College;
	
	static void method1() {
		TestP5 t1 = new TestP5();
		t1.Name = "Chandu";
		t1.roll_num = 1;
		t1. batch = 81;
		t1. mobile = "9885339198";
		t1. College = "MVGR";
		t1.method2();
	}
	
	void method2()
	{
		
		System.out.println("Student Name :"+Name);
		System.out.println("Student roll:"+roll_num);
		System.out.println("Student batch:"+batch);
		System.out.println("Student mobile:"+mobile);
		System.out.println("Student College:"+College);
		
	}
	public static void main(String[] args) {
        method1();	}

}
