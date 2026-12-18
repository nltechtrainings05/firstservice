package org.nltechtrainings.sync;

public class Counter
{
    int count;
    //	public void increment()
    public synchronized void increment()
    {
        count++;
    }
}

