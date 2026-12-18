package org.nltechtrainings.abstraction;

public interface Payment2 {
    default void makePayment(double amount){
        System.out.println("Default Payment2");
    }
}
