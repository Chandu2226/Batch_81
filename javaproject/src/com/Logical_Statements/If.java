package com.Logical_Statements;

import java.util.Scanner;

//1. Take an integer input and print "Positive" if the number is greater than zero. if the number is less than zero print "negative".

//3. Given an integer, print "Even" if it is divisible by 2 else print "odd"

public class If {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		if(a >= 0)
			System.out.println("Positive");
		else {
			System.out.println("Negative");
		}

	}

}
