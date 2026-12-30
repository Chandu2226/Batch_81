package com.Logical_Statements;

import java.util.Scanner;

// 2. Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).

public class Factorial {
	
	int Fact(int n) {
		int sum = 1;	
		for(int i = n;i >= 1;i--) {
			sum = sum * i;			
		}
		return sum;
	}

 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int result = Fact(n);
		System.out.println(result);
				

	}

}
