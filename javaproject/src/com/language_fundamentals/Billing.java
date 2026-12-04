package com.language_fundamentals;

public class Billing {
	
	byte itemCount = 20;
	double itemPrice = 20000;
	int discount = 20;
	char grade = 'A';
	String cal;
	
	double exactDiscount =discount;
	
	double subtotal = itemPrice * itemCount;
	
		double finalBill = (subtotal -(subtotal * exactDiscount/100));

		double roundBill = (int)finalBill;
		
		int gradeCode = grade;
		
	 void main() {
		
		System.out.println("Final_Bill :" +finalBill);
		System.out.println("Rounded_Bill :" +roundBill);
		System.out.println("GradeCode :" +gradeCode);
		


	}

}
