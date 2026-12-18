package org.nltechtrainings.exceptions;

public class ThrowsExceptionClass {

    public void show() throws ClassNotFoundException {
        Class.forName("Calc");
    }

}
