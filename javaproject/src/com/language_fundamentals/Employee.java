package com.language_fundamentals;

public class Employee {
	
	static int emp_id = 101;
	int employee_id;
	String emp_name;
	long mobile_num;
	String dept_name;
	float base_sal;
	float total_sal;
	byte age;
	private static boolean True;
	private static boolean False;
	boolean active = True;
	char gender;
	float bonus;
	
	{
		employee_id = emp_id++;
	}
	static void method1() {
		Employee e = new Employee();
		Employee e1 = new Employee();
		e.emp_name = "Chandu";
		e.mobile_num = 9885339198L;
		e.dept_name = "CSE";
		e.base_sal = 50000;
		e.age = 21;
		e.active = True;
		e.gender = 'M';
		e.bonus = 10000;
		e.total_sal();
		e.method2();
		
		e1.emp_name = "Varun";
		e1.mobile_num = 6305339198L;
		e1.dept_name = "CSE";
		e1.base_sal = 40000;
		e1.age = 23;
		e1.active = False;
		e1.gender = 'M';
		e1.bonus = 10000;
		e1.total_sal();
		e1.method2();
			
		
	}
	
	void method2() {
		
		System.out.println("Employee ID :"+employee_id);
		System.out.println("Employee name :"+emp_name);
		System.out.println("Mobile Number :"+mobile_num);
		System.out.println("Department name :"+dept_name);
		System.out.println("Base Salary :"+base_sal);
		System.out.println("Total Salary :"+total_sal);
		System.out.println("Age :"+age);
		System.out.println("Active :"+active);
		System.out.println("Gender :"+gender);
		System.out.println("Bonus"+bonus);



	}

	 void total_sal() {
		 
		total_sal = base_sal + bonus;
	}

	public static void main(String[] args) {
		
		method1();
	}

}
