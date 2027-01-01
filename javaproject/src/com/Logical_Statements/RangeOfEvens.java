package com.Logical_Statements;

import java.util.Scanner;

/* 1. Given a positive integer n (e.g., n = 28), check whether it is a Perfect Number or not. A number is perfect if the sum of its proper divisors is equal to the number itself.
Example: 1 + 2 + 4 + 7 + 14 = 28.
2. Given a positive integer n (e.g., n = 10), calculate the sum of all even numbers from 1 to n using a for loop.*/

public class RangeOfEvens {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum =0;
		for(int i = 1;i<=n;i++) {
			if(i % 2 == 0) {
				sum = sum + i;
				System.out.println(i);
			}
		}
		System.out.println(sum);

	}

}
