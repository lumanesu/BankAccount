/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banksystem;

/**
 *
 * @author 25006285
 */
public class OverdraftAccount extends BankAccount {
    private double overdraftLimit;
    
    public OverdraftAccount() {
        super();
        overdraftLimit = 0;
    }
    
    public OverdraftAccount(double limit) {
        super();
        overdraftLimit = limit;
    }
    
    public OverdraftAccount(double amount, double limit) {
        super(amount);
        overdraftLimit = limit;
    }

    public void setOverdraft(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
    
}
