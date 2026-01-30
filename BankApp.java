package com.bank.finance;

// Interface
interface InterestRate {
    double calculateInterest(double amount);
}

// Savings Account
class SavingsAccount implements InterestRate {
    public double calculateInterest(double amount) {
        return amount * 0.04; // 4% interest
    }
}

// Current Account
class CurrentAccount implements InterestRate {
    public double calculateInterest(double amount) {
        return amount * 0.02; // 2% interest
    }
}

// Loan Account
class LoanAccount implements InterestRate {
    public double calculateInterest(double amount) {
        return amount * 0.06; // 6% interest
    }
}

// Main Program
public class Main {
    public static void main(String[] args) {

        double amount = 10000;

        InterestRate savings = new SavingsAccount();
        InterestRate current = new CurrentAccount();
        InterestRate loan = new LoanAccount();

        System.out.println("Savings Account Interest: " + savings.calculateInterest(amount));
        System.out.println("Current Account Interest: " + current.calculateInterest(amount));
        System.out.println("Loan Account Interest: " + loan.calculateInterest(amount));
    }
}