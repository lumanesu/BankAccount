/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banksystem;

/**
 *
 * @author 25006285
 */
public class CurrentAccount extends BankAccount {
    private double INTEREST_RATE;
    
    public CurrentAccount() {
        super();
    }
    
    public CurrentAccount(double amount) {
        super(amount);
    }

    public double getINTEREST_RATE() {
        return INTEREST_RATE;
    }

    public void setINTEREST_RATE(double INTEREST_RATE) {
        this.INTEREST_RATE = INTEREST_RATE;
    }
}
