package com.Logical_Statements;

import java.util.Scanner;

//2. Check if a given year is a leap year using nested conditions:• Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.  */


public class Leap {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int year = sc.nextInt();
		if((year % 400 == 0 ||year % 4 == 0 )|| year % 100 ==0) {
			System.out.println("leap year");
		}else {
			System.out.println("not leap year");
		}
		

	}

}
