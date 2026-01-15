/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Huang.Eric;

/**
 *
 * @author 芒果
 */
public class Account {
    private static int counter = 1;

    private int number;
    private double balance;
    private String holder;
    
    public Account(double balance, String holder) {
        this.balance = balance;
        this.holder = holder;
        this.number = this.counter;
        this.counter++;
    }
    
    public static int getCounter(){
        return counter;
    }
    
    
    /*Getter and Setter*/
    public int getNumber() {
        return number;
    }

    public double getBalance() {
        return balance;
    }

    public String getHolder() {
        return holder;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }
}