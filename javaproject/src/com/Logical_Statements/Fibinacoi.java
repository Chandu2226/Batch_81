package com.Logical_Statements;

import java.util.Scanner;

public class Fibinacoi {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n =sc.nextInt();
		int n1 =0;
		int n2 =1;
		System.out.println(n1 +" "+ n2);
		for(int i =1;i< 10;i++) {
			int sum = n1 + n2;
				n1=n2;
				n2 =sum;
				System.out.println(sum);
		}
		
	}

}
