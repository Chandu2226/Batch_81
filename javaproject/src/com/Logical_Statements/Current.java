package com.Logical_Statements;

import java.util.Scanner;

/* 
Java :

1. Calculate the total electricity bill based on units consumed:
      • First 50 units: ₹0.50/unit
      • Next 100 units (51–150): ₹0.75/unit
      • Next 100 units (151–250): ₹1.20/unit
      • Above 250 units: ₹1.50/unit
*/
public class Current {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int unit = sc.nextInt();
		if(unit > 0 && unit <=50) {
			unit  = (int) (unit *0.50);
			System.out.println(unit);
		}else if(unit >= 51 && unit <= 150) {
			unit = (int) (unit * 0.75);
			System.out.println(unit);
		}else if(unit >= 151 && unit <= 250) {
			unit = (int) (unit *1.20);
			System.out.println(unit);
		}else if(unit > 250) {
			unit = (int) (unit * 1.50);
			System.out.println(unit);
		}else {
			System.out.println("Invalid Number");
		}
	}

}
