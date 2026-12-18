package org.nltechtrainings.inheritance;

public class Child extends Parent{

    @Override
    public int showAndAdd(int a, int b){
        System.out.println("Child class");
        return a+b;
    }
}
