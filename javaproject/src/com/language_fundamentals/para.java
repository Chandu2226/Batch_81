package com.language_fundamentals;

public class para {
	
	int Student_id;
	String Student_name;
	int age;
	int marks;
	
	

	public para(int student_id, String student_name) {
		this(student_id,student_name,18,95);
		this.Student_id = student_id;
		this.Student_name = student_name;
	}
	
	
	
	public para(int student_id, String student_name, int age, int marks) {
		Student_id = student_id;
		Student_name = student_name;
		this.age = age;
		this.marks = marks;
	}



	void display() {
		System.out.println("Student Id :"+Student_id);
		System.out.println("Studetn Name:"+Student_name);
	}



	public static void main(String[] args) {
		
		para p = new para(0, null);
		p.display();
	

	}

}
