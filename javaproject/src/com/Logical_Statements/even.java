package com.Logical_Statements;

//2.Write a Java program to print even and odd numbers separately from 1 to N.

public class even {
	
	static void Even() {
		
		for(int i =0;i<=10;i++) {
			if(i % 2 == 0) {
				System.out.println(i);
			}
		}
		
	}
	
	static void Odd() {
		for(int i=0;i<= 10;i++) {
			if(i % 2 == 1) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		
		System.out.println("Even Numbers");
		Even();
		System.out.println("Odd Numbers");
		Odd();
		
		}

	}

