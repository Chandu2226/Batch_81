package com.Logical_Statements;

import java.util.Scanner;

// 1. Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).


public class Table {

	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		table(n);
		sc.close();

	}
	
	
	static void table(int n) {
		int sum = 0;
		
		for(int i = 2;i <= 10;i++) {
			sum = n*i;
			System.out.println(sum);
		}
	}


}
