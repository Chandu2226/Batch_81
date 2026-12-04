package java_fundamentals;

class TestP9 {
	
	protected void finalize() throws Throwable{
		System.out.println("garbage collected");
	}
	
    TestP9 ref;
    public static void main(String[] args) {
        TestP9 a = new TestP9();
        TestP9 b = new TestP9();
        TestP9 c = new TestP9();
        a.ref = b;
        b.ref = c;
        c.ref = a;
        b = null; 
        System.gc();
    }}
