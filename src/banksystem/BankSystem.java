/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banksystem;

/**
 *
 * @author 25006285
 */
public class BankSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CurrentAccount b1 = new CurrentAccount(2000);
        OverdraftAccount b2 = new OverdraftAccount(4000, 10000);
        
        b1.displayBalance();
        b2.displayBalance();
        
        b1.deposit(500);
        System.out.println(b1.roundMoney(29.1876453));
    }
    
}
