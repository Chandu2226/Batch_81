package com.language_fundamentals;

public class methods_4 {
	
	int add(int a , int b) {
		return a+b;
	}
	
	int sub(int a , int b) {
		return a-b;
	}
	
	int divide(int a, int b) {
		return a/b;
	}

	public static void main(String[] args) {
		
	
methods_4 s=new methods_4();


int sum=s.add(10, 30);

System.out.println(sum);

int diff=s.sub(sum, 10);
System.out.println(diff);

int div = s.divide(sum, diff);
System.out.println(div);

		
	}

}
