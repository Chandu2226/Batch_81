package java_fundamentals;

public class account {
	static int sno=102;
	String  holder_name;
	long mobile_num;
	String IFSC_Code;
	float Balance;
	
	{
		sno++;
	}
	
	static void method1() {
		
		account s = new account();
		s.holder_name = "chandu";
		s.mobile_num = 9885339198L;
		s.IFSC_Code = "SBIN0010250";
		s.Balance = 50000;
		s.method2();
		
	}
	
	void method2()
	{
		System.out.println("account number :"+sno);
		System.out.println("Holder Name :"+holder_name);
		System.out.println("mobile number :"+mobile_num);
		System.out.println("IFSC Code :"+IFSC_Code);
		System.out.println("Balance :"+Balance);

	}
	public static void main(String[] args) {
		
		method1();
  
	}

}
