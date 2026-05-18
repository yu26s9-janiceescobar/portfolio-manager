package com.pluralsight.finance;

public class CreditCard implements Valuable{
    private String name;
    private String accountNumber;
    private double balance;
    public CreditCard(String name, String accountNumber, double balance){
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public int compareTo(Valuable other){
        return Double.compare(this.getValue(), other.getValue());
    }
    public double getValue(){
        return balance;
    }
    public void charge(double amount){
        balance += amount;
    }
    public boolean pay(double amount){
        if ((balance - amount) > 0 ){
            balance -= amount;
            return true;
        }
        return false;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return -balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
