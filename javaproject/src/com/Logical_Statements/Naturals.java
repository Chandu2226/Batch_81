package com.Logical_Statements;

/* 1.Write a Java program to calculate the sum of the first N natural numbers.
2.Write a Java program to print even and odd numbers separately from 1 to N.
3.Write a Java program to find all factors of a given number. */

public class Naturals {

	 int sumOfN() {
        int sum = 0;
		
	for(int i = 0;i <=10;i++) {
			
			sum = sum + i; 

	}
	return sum;
	}


     void main(String[] args) {
		
		int sum = sumOfN();
		System.out.println(sum);
		

	}

}
