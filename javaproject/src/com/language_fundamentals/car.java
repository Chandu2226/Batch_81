package com.language_fundamentals;

public class car {
	String model;
	String brand;
	int year;
	
	
	

	public car(String model, String brand, int year) {
		this.model = model;
		this.brand = brand;
		this.year = year;
	}
		

	public car(String model, String brand) {
		this(model,brand,2026);
		this.model = model;
		this.brand = brand;
	}


	public static void main(String[] args) {
		car c =new car("comit","MG");
		System.out.println("Brand :"+c.brand);
		System.out.println("Model :"+c.model);
		System.out.println("year :"+c.year);

	}

}
