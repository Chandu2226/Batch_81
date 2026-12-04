package java_fundamentals;



class TestP7 {
	
	protected void finalize() throws Throwable {
		 System.out.println("Garbage collected");
		}

	public static void main(String[] args) {
		TestP7 a = new TestP7();
        TestP7 b = new TestP7();
        TestP7 c = a;

        a = b;
        b = null;
        System.gc();
	}

}
