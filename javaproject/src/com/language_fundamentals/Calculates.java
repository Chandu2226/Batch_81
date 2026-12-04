package com.language_fundamentals;

public class Calculates {
	
	
	//gst = mbpice * gst/100;
	
	
	public static void main(String[] args) {
		
		int mobile = 15000;
		long bank_balance = 500000000L;
		float gst_percentage =18.5F;
		double dis_percentage = 12.5;
		
		
		float gst= mobile * gst_percentage/100;
		double discount =mobile  * dis_percentage/100;
		double balance=bank_balance-discount;
		double total=balance+gst;
		
		System.out.println("gst :"+gst);
		System.out.println("discount :"+discount);
		System.out.println("balance :"+balance);
		System.out.println("total :"+total);
	}
}
