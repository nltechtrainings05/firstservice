package org.nltechtrainings.multithreading;

public class Three implements Runnable{
    @Override
    public void run(){
        for (int i=0;i<100;i++) {
            System.out.println("Bye");
        }
    }
}
