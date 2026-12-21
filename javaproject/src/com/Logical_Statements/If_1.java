package com.Logical_Statements;

import java.util.Scanner;

//2. Store a hardcoded string "Java123". Take a string input and print "Access Granted" if both strings match.


public class If_1 {
	String b;

	public static void main(String[] args) {
		String a ="Java123";

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Value:");
		String b = sc.next();
		
		if(a.equals(b)) 
			System.out.println("Access Granted");
		else
			System.out.println("Access Denied");

	}

}
