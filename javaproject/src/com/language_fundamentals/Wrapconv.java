package com.language_fundamentals;

import java.math.BigInteger;

public class Wrapconv {
	

	Integer i1= 200;
	String s1= "Srikanth";
	Character c1 ='A';
	Boolean b1 = true;
	int i2 = i1;
	BigInteger b2 = new BigInteger("2394067854595056505656");

	public static void main(String[] args) {

		
		
		Wrapconv t11 = new Wrapconv();
		
		System.out.println("Integer :"+t11.i1);
		System.out.println("String :"+t11.s1);
		System.out.println("Conversion :"+t11.i2);
		System.out.println("Boolean :"+t11.b1);
		System.out.println("Character :"+t11.c1);
		System.out.println("BigInteger :"+t11.b2);
		
  
		

	}

}
