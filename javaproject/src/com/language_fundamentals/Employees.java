package com.language_fundamentals;


public class Employees {

	int eid;
	String ename;
	double esal;
	int eage;

	// parameterized constructor
	Employees(int eid, String ename, double esal, int eage) {
		System.out.println("Parameterized constructor ");
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.eage = eage;
	}


	Employees() {
		System.out.println("no arg construcor called ");
		eid = 100;
		ename = "unknown";
		esal = 10000.00;
		eage = 21;
	}

	void main(String[] args) {
		System.out.println("main method strated ");



		Employees emp2 = new Employees(1, "Srikanth", 100000.00, 26);
		emp2.employeeInfo();

		System.out.println("main method ended ");
	}

	void employeeInfo() {
		System.out.println("Employee ID : " + eid);
		System.out.println("Employee Name : " + ename);
		System.out.println("Employee Salary : " + esal);
		System.out.println("Employee Age : " + eage);
		System.out.println("************************************");
	}

}
