package com.learning;

public class PiggyBank {
    private String ownerName;
    private double money;

    // Constructor
    public PiggyBank(String ownerName) {
        this.ownerName = ownerName;
        this.money = 0.0;
    }

    // Method to add money
    public void addMoney(double amount) {
        money += amount;
        System.out.println("Added " + amount + " baht into " + ownerName + "'s piggy bank");
    }

    // Method to show current money
    public void showMoney() {
        System.out.println("In " + ownerName + "'s piggy bank, there is " + money + " baht");
    }
}

