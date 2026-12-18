package com.operators;

/*3. Evaluate the following expression and display the final values. Reassign new values and repeat.

I/P:

int a = 10, b = 5, c = 3;

int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++; */

public class Increment {
	
	int a = 10;
	int b = 5;
	int c = 3;

	
	void display() {
		
		int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;
		System.out.println(d);
	}

	public static void main(String[] args) {
		
		Increment d1 = new Increment();
				

		d1.display();
	}

}
