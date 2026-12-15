package com.language_fundamentals;

//Create an "Employee" class with "employeeId", "employeeName", and "salary". 
//Create a parameterized constructor and a copy constructor to copy the details of an existing employee into a new object.
//Generate a unique employee ID for every new object using a static counter.

public class paras {
	 static int id = 101;
	String emp_name;
	static int Emp_id;
	double salary;
	

	
	
	

	public paras(String emp_name,double salary) {
		this.Emp_id = id++;
		this.emp_name = emp_name;
		this.salary = salary;
	}
	
	




	 paras(paras p1) {
		 this.Emp_id = id++;
		this.emp_name =p1.emp_name;
		this.salary = p1.salary;
	}






	public static void main(String[] args) {
		
		paras p =new paras("Vijay",100000);
		paras p1 = new paras(p);
		System.out.println("employee ID :"+Emp_id);
		System.out.println("Employee Name :"+p.emp_name);
		System.out.println("Salary :"+p.salary);
		System.out.println("employee ID :"+paras.id);
		System.out.println("Employee Name :"+p1.emp_name);
		System.out.println("Salary :"+p1.salary);

	}

}
