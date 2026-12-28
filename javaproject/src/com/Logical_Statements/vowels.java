package com.Logical_Statements;

import java.util.Scanner;

/* 
1. Take a single alphabet character and check whether it is a vowel (a, e, i, o, u in both cases) or a consonant.

2. Take an amount in INR and a target currency code ("USD", "EUR", "GBP", "JPY"), then print the converted amount. */

public class vowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String str= "";
		do {
		String ch = sc.next().toLowerCase();

		switch (ch) {
		case "a" -> {
			if (ch.equalsIgnoreCase("a")) {
				System.out.println("vowel");
			}
		}
		case "e" -> {
			if (ch.equalsIgnoreCase("e")) {
				System.out.println("vowel");
			}
		}
		case "i" ->{
			if (ch.equalsIgnoreCase("i")) {
				System.out.println("vowel");
			}
		}
		case "o" ->{
			if (ch.equalsIgnoreCase("o")) {
				System.out.println("vowel");
			}
		}
		case "u" ->{
			if (ch.equalsIgnoreCase("u")) {
				System.out.println("vowel");
			}
		}
		default -> System.out.println("constants");

		}
		
		System.out.println("If u want to continue enter Y for Yes N for No");
		str = sc.next();

	}while(str.equalsIgnoreCase("y"));
		
	}

}
