/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banksystem;

/**
 *
 * @author 25006285
 */
public class BankAccount {
    private double balance;
    
    public BankAccount() {
        balance = 0;
    }
    
    public BankAccount(double amount) {
        balance = amount;
    }
    
    public void displayBalance() {
        System.out.println("Current balance: "+balance);
        System.out.println("");
    }
    
    public void deposit(double amount) {
        System.out.println("Old balance:"+balance);
        balance += amount;
        System.out.println("New balance:"+balance);
        System.out.println("");
    }
    
    public void withdraw(double amount) {
        System.out.println("Old balance:"+balance);
        balance -= amount;
        System.out.println("New balance:"+balance);
        System.out.println("");
    }

    public double getBalance() {
        return balance;
    }
    
    public String roundMoney(double amount) {
        return String.format(java.util.Locale.UK, "%.2f", amount);
    }
}
