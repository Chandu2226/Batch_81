package com.language_fundamentals;


public class Product {

	String productName;
	int price;
	
	Product(String productName,int price)
	{
		this.productName = productName;
		this.price = price;
		
		
	}
	
	 Product(Product obj2) {
		 this.productName = obj2.productName;
			this.price = obj2.price;
		
	}

	public static void main() {
		
		Product obj = new Product("iphone",70000);
		Product obj2 = new Product(obj);
		obj.display();
		obj2.display();
	}
		
		void display() {
		System.out.println("Product Name :" +productName);
		System.out.println("Price :"+price);
		
	}
}
