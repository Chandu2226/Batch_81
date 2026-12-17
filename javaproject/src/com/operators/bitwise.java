package com.operators;

import java.util.Scanner;

//1. Write a Java program to swap two integer numbers without using a temporary variable. Use bitwise operator to swap the values. Read two numbers from the user and display the values before and after swapping.

public class bitwise {

	public static void main(String[] args) {
		
		int a;
		Scanner sc = new Scanner(System.in);
		a = sc.nextInt();
		System.out.println(a);
		int b;
		b = sc.nextInt();
		System.out.println(b);
	
		
		
		a = a ^ b;
		b = a^b;
		a = a^b;
		
		System.out.println(a);
		System.out.println(b);
		

	}
}
