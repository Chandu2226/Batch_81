package com.Logical_Statements;

import java.util.Scanner;

//3.Write a Java program to find all factors of a given number. */

public class Factors {
	
	static int n;
	static int n1;
	
	static int factors(int n,int n1) {
		int sum = 0;
		
		for(int i = n; i <= n1;i++) {
			
			if(n1 % i == 0) {
				
				sum =sum + i;
				System.out.println(i);

//				System.out.println(sum);
			}
			
			
		}
		return sum;
		
	}

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the start number");
	 n =sc.nextInt();
	 System.out.println("Enter the end number");
	 n1 =sc.nextInt();
	 int result = factors(n,n1);
	 System.out.println("sum"+result);
	
	
		

	}

}
