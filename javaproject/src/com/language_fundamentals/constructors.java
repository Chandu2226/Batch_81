package com.language_fundamentals;

public class constructors {

	static String Companyname = "vcube";
	String empname;
	double salary;

	constructors(String Empname, double Salary) {
		empname = Empname;
		salary = Salary;
	}

	void display() {
		System.out.println("Company Name :" + Companyname);
		System.out.println("Employee Name :" + empname);
		System.out.println("Employee Salary:" + salary);
	}

	public static void main(String[] args) {

		constructors c = new constructors("Bharath", 100000.0);
		constructors c2 = new constructors("Jeevan", 100000);

		System.out.println("Company Name :" + Companyname);
		System.out.println("Employee Name :" + c.empname);
		System.out.println("Employee Salary :" + c.salary);
		c2.display();

	}

}
