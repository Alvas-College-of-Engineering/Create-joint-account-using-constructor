package com.bank.model;

public class JointAccount {
    private int id;
    private String accountNumber;
    private String holder1Name;
    private String holder2Name;
    private double balance;

    // Parameterized Constructor
    public JointAccount(String accountNumber, String holder1Name, 
                        String holder2Name, double balance) {
        this.accountNumber = accountNumber;
        this.holder1Name   = holder1Name;
        this.holder2Name   = holder2Name;
        this.balance       = balance;
    }

    public JointAccount(int id, String accountNumber, String holder1Name,
                        String holder2Name, double balance) {
        this.id            = id;
        this.accountNumber = accountNumber;
        this.holder1Name   = holder1Name;
        this.holder2Name   = holder2Name;
        this.balance       = balance;
    }

    // Getters & Setters
    public int getId()                        { return id; }
    public String getAccountNumber()          { return accountNumber; }
    public String getHolder1Name()            { return holder1Name; }
    public String getHolder2Name()            { return holder2Name; }
    public double getBalance()                { return balance; }
    public void setBalance(double balance)    { this.balance = balance; }
}