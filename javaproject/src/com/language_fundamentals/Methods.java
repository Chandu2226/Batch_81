package com.language_fundamentals;

import java.util.Scanner;

public class Methods {

	 void main(String[] args) {
		
		System.out.println("Main started");
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter the first Name :");
		String fn = sc.nextLine();
		System.out.println("Enter the last name :");
		String ln = sc.next();
		fullname(fn,ln);
		System.out.println("Enter the Age :");
		int Age = sc.nextInt();
		getAge(Age);
		System.out.println("Enter the gender :");
		char gen = sc.next().charAt(0);
		genderInfo(gen);
		System.out.println("Enter the height :");
		float h = sc.nextFloat();
		System.out.println("Enter the weight: ");
		double w = sc.nextDouble();
		heightWeightInfo(h,w);
	}

   void fullname(String fname, String lname)
  {
	  String fname1 = fname +" "+ lname;
	  System.out.println("Full Name :"+fname1);
	  
  }
   
   void getAge(int Age){
	   System.out.println("Age :"+Age);
   }
   
   void genderInfo(char gen)
   {
	   System.out.println("Gender :"+gen);
   }
   
   void heightWeightInfo(float height,double weight)
   {
	   System.out.println("height :"+height);
	   System.out.println("Weight :"+weight);
   }
}
