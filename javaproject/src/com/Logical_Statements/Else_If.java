package com.Logical_Statements;

import java.util.Scanner;

//1. Take a person's age as input. Print if they are eligible to vote (18+). If they are 60 or older, also print that they qualify for senior citizen benefits.

public class Else_If {

	public static void main(String[] args) {
		int age;
		Scanner sc = new Scanner(System.in);
		age = sc.nextInt();
		if (age >= 60) {
			System.out.println("also qualify for senior citizen");
		} else if (age >= 18) {
			System.out.println("Elgible");
		} else {
			System.out.println("Not Eligible");
		}
	}

}
