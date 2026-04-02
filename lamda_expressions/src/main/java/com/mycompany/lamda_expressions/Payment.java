/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lamda_expressions;

/**
 *
 * @author meetpanchal
 */

@FunctionalInterface
interface PaymentStrategy {
    void makePayment(double amount);
}

class CreditCard {
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}

class UPI {
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}

class DebitCard {
    public void makePayment(double amount) {
        System.out.println("Paid ₹" + amount + " using Debit Card");
    }
}

class OnlineStore {

    public void processPayment(double amount, PaymentStrategy strategy) {
        strategy.makePayment(amount);
    }
}


public class Payment {

    public static void main(String[] args) {

        OnlineStore store = new OnlineStore();

        CreditCard creditCard = new CreditCard();
        UPI upi = new UPI();
        DebitCard debitCard = new DebitCard();

      
        store.processPayment(2500.00, amount -> creditCard.makePayment(amount));

       
        store.processPayment(1200.50, amount -> upi.makePayment(amount));

      
        store.processPayment(1800.75, amount -> debitCard.makePayment(amount));
    }
}
