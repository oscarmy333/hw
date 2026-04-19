package org.example;

import java.util.*;

abstract class BankAccount {

    private String accountNumber;

    private String accountHolder;

    private double balance;


    // Constructor

    public BankAccount(String accountNumber, String accountHolder, double balance) {

        this.accountNumber = accountNumber;

        this.accountHolder = accountHolder;

        this.balance = balance;

    }


    // Getters and Setters

    public String getAccountNumber() {

        return accountNumber;

    }


    public void setAccountNumber(String accountNumber) {

        this.accountNumber = accountNumber;

    }


    public String getAccountHolder() {

        return accountHolder;

    }


    public void setAccountHolder(String accountHolder) {

        this.accountHolder = accountHolder;

    }


    public double getBalance() {

        return balance;

    }


    public void setBalance(double balance) {

        this.balance = balance;

    }


    // Abstract Methods

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public abstract void displayAccountInfo();

}


// SavingsAccount class

class SavingsAccount extends BankAccount {

    private double interestRate;


    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {

        super(accountNumber, accountHolder, balance);

        this.interestRate = interestRate;

    }


    @Override

    public void deposit(double amount) {

        if (amount > 0) {

            setBalance(getBalance() + amount);

            System.out.println("Depositó " + amount + " a cuenta de ahorros.");

        } else {

            System.out.println("Monto de depósito no válido!");

        }

    }


    @Override

    public void withdraw(double amount) {

        if (amount > 0 && getBalance() >= amount) {

            setBalance(getBalance() - amount);

            System.out.println("Retiró " + amount + " de la cuenta de ahorros.");

        } else {

            System.out.println("Saldo insuficiente o importe inválido!");

        }

    }


    @Override

    public void displayAccountInfo() {

        System.out.println("\n--- Información de Cuenta de Ahorros ---");

        System.out.println("Número de cuenta: " + getAccountNumber());

        System.out.println("Titular de la cuenta: " + getAccountHolder());

        System.out.println("Balance: " + getBalance());

        System.out.println("Tasa de interés: " + interestRate + "%");

    }

}


// CheckingAccount class

class CheckingAccount extends BankAccount {

    private double overdraftLimit;


    public CheckingAccount(String accountNumber, String accountHolder, double balance, double overdraftLimit) {

        super(accountNumber, accountHolder, balance);

        this.overdraftLimit = overdraftLimit;

    }


    @Override

    public void deposit(double amount) {

        if (amount > 0) {

            setBalance(getBalance() + amount);

            System.out.println("Depositado " + amount + " a cuenta corriente.");

        } else {

            System.out.println("Monto de depósito no válido!");

        }

    }


    @Override

    public void withdraw(double amount) {

        if (amount > 0 && (getBalance() + overdraftLimit) >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Retiró " + amount + " de cuenta corriente.");

        } else {
            System.out.println("Excede el límite de sobregiro o un monto no válido!");
        }
    }


    @Override

    public void displayAccountInfo() {

        System.out.println("\n--- Información de cuenta corriente ---");

        System.out.println("Número de cuenta: " + getAccountNumber());

        System.out.println("Titular de la cuenta: " + getAccountHolder());

        System.out.println("Balance: " + getBalance());

        System.out.println("Límite de sobregiro: " + overdraftLimit);

    }

}


// Main class

public class Main {

    public static void main(String[] args) {

        // Create Savings Account

        SavingsAccount savings = new SavingsAccount("S001", "Oscar", 5000.0, 4.5);

        savings.displayAccountInfo();


        savings.deposit(1500);

        savings.displayAccountInfo();


        savings.withdraw(2000);

        savings.displayAccountInfo();


        // Create Checking Account

        CheckingAccount checking = new CheckingAccount("C001", "Raul", 2000.0, 1000.0);

        checking.displayAccountInfo();

        checking.deposit(500);

        checking.displayAccountInfo();

        checking.withdraw(2700);

        checking.displayAccountInfo();

    }

}

