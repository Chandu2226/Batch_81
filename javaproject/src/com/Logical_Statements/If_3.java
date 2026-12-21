package com.Logical_Statements;

import java.util.Scanner;

//3. Given an integer, print "Even" if it is divisible by 2 else print "odd"


public class If_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		if(a % 2 == 0)
			System.out.println("Even");
		else
			System.out.println("Odd");

	}

}
