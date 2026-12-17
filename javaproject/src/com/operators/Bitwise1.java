package com.operators;

import java.util.Scanner;

//2. Write a Java program to check whether a given number is even or odd using the bitwise operator.


public class Bitwise1 {
	
	public static void main(String[] args) {
		
		int a;
		Scanner sc = new Scanner(System.in);
		a=sc.nextInt();
		
		
		if((a & 1)== 0) {
			System.out.println("even");
		}else {
			System.out.println("odd");
		}
	}

}
