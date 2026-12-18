package org.nltechtrainings.multithreading;

import java.util.Date;

public class Demo {
    public static void main(String[] args) throws NumberFormatException, InterruptedException {

        One obj1=new One();
        Two obj2=new Two();

//        obj1.start();
//        obj2.start();

        //Date startDate = new Date();
        obj1.start();
        Thread.sleep(2);
        obj2.start();
        //Date endDate = new Date();
        //System.out.println(endDate.getTime()-startDate.getTime());

    }

}
