package org.nltechtrainings.multithreading;

import java.util.Date;

public class Demo2 {
    static void main() throws InterruptedException {
        Runnable obj1 = new Runnable() {
            public void run(){
                for (int i=0;i<100;i++) {
                    System.out.println("Hi");
                    try {
                        Thread.sleep(5);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        Runnable obj2 = new Three();

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);
        t1.start();
        Thread.sleep(2);
        t2.start();


    }
}
