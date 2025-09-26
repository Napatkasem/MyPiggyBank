package com.learning;

public class Main {
    public static void main(String[] args) {
        // Create PiggyBank object
        PiggyBank myBank = new PiggyBank("Nong Porjai");

        // Show initial balance
        myBank.showMoney();

        // Add money
        myBank.addMoney(20);
        myBank.addMoney(50);

        // Show updated balance
        myBank.showMoney();
    }
}