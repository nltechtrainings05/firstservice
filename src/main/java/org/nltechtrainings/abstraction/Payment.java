package org.nltechtrainings.abstraction;

public interface Payment {
    default void makePayment(double amount){
        System.out.println("Default Payment");
    }
}
