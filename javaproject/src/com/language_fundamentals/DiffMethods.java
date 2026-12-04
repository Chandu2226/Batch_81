package com.language_fundamentals;

public class DiffMethods {
	
	int a = 22;
	int b = 33;
	
      void sum() {
		System.out.println("Sum :"+a+b);
	}
      
      void mul() {
    	  System.out.println("Mul :"+a * b);
      }

      void div() {
    	  System.out.println("Division :"+ a/b);
      }
      
      void sub() {
    	  System.out.println("Sub :"+ (a-b));
      }
	public static void main(String[] args) {
		
		DiffMethods x = new DiffMethods();
		x.sum();
		x.mul();
		x.div();
		x.sub();

	}

}
