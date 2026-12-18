package org.nltechtrainings.multithreading;

public class One extends Thread{
    public void run()
    {
        for(int i=1;i<=100;i++)
        {
            System.out.println("Hi");
        }
    }

}
