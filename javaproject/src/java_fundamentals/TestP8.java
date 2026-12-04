package java_fundamentals;

class TestP8 {
	
	protected void finalize() throws Throwable {
		System.out.println("garbage collected");
	}
    public static void main(String[] args) {
        TestP8 a = new TestP8();
        TestP8 b = new TestP8();
        TestP8 c = new TestP8();
        a = b;
        b = c;
        c = null;
        System.gc();
        
    }
}
        
