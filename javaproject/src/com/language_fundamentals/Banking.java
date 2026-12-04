package com.language_fundamentals;

import java.util.Scanner;

public class Banking {
	
	Double Balance = 10000.0;
	
	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Amount you want to Deposit :");
		double Amount = sc.nextDouble();
		deposit(Amount);
		System.out.println("Enter the amount to withdraw :");
		double Amount1 = sc.nextDouble();
		withdraw(Amount1);
		
	}
	
	void checkBalance()
	{
		System.out.println("The balance in the Account :"+Balance);
	}
	
	void deposit(double Amount)
	{
		if(Amount < Balance)
		{
			System.err.println("Invalid Ammount");
		}
		else {
		Balance = Balance + Amount;
		System.out.println("Enter the Amount :"+Amount);
		}
		checkBalance();
		
	}
	
	void withdraw(double Amount)
	{
		if(Amount > Balance) {
			System.err.println("invalid Amount");
		}
		else {
		Balance = Balance - Amount;
		System.out.println("withdrawl Amount :"+Amount);
		}
		checkBalance();
	}

}
