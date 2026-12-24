package com.Logical_Statements;

import java.util.Scanner;

/* 1. Take an integer (1 to 7) and print the corresponding day name (e.g., 1 -> Monday). Handle invalid numbers in the default block.

2. First, ask the user to choose a category (1. Veg, 2. Non-Veg). Inside each case, use a nested switch to let them pick one specific dish and print its final price. */

public class Switch_Stmt {
	
	 

	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn;
		do{
		int day = sc.nextInt();


		switch(day) {

		
		case 1  -> System.out.println("Monday");
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default -> System.out.println("Invalid Number");
		}
		System.out.println("If u want to enter again press yes for Y no for n");
		yn = sc.next();

		


	}while(yn.equalsIgnoreCase("y"));

}
}
