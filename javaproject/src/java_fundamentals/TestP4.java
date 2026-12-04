package java_fundamentals;

public class TestP4 {

	protected void finalize() throws Throwable {
            System.out.println("Cleaning up resources before destruction.");
        } 
	
	void hello(){
		System.out.println("hello");
		TestP4 t4 = new TestP4();
		System.out.println("hello");
		

	}
	public static void main(String[] args) {
       System.out.println("main method started");
       TestP4 t1 = new TestP4();
       TestP4 t2 = new TestP4();
       TestP4 t3 = new TestP4();
      
       
       
       {
       t1=t2;
       t2 = null;
       System.out.println(t3);
       new TestP4().hello();
       System.gc();

       }
	}
//nullifying the object
	
}
