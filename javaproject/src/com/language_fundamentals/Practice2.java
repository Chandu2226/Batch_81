package com.language_fundamentals;

public class Practice2 {
    public static void main(String[] args) {

        int priceOfPencil = 7;

        int Balance = 100;

        int pencilsPurchased = Balance / priceOfPencil;
        int remainingBalance =Balance % priceOfPencil;

        System.out.println("Pencils purchased: " + pencilsPurchased);
        System.out.println("Remaining balance: " + remainingBalance);
    }
}