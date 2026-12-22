package com.Logical_Statements;

import java.util.Scanner;

/*2. Student Grading System: Take marks (0–100) as input and assign a grade:
    • 90–100: Grade A
    • 80–89: Grade B
    • 70–79: Grade C
    • 60–69: Grade D
    • Below 60: Fail
    • Also handle invalid input
      (less than 0 or greater than 100).*/

public class Else_If2 {

	public static void main(String[] args) {
		int Marks;
		Scanner sc = new Scanner(System.in);
		Marks =sc.nextInt();
		if(Marks <= 0 || Marks > 100) {
			System.out.println("Invalid Marks");
		}else if(Marks >= 90 && Marks <=100) {
			System.out.println("A");
		}else if(Marks >= 80 && Marks <=89){
			System.out.println("B");
		}else if(Marks >= 70 && Marks <=79) {
			System.out.println("C");
		}else if(Marks >=60 && Marks <=69) {
			System.out.println("D");
		}else if(Marks < 60) {
			System.out.println("Fail!");
		}


	}

}
