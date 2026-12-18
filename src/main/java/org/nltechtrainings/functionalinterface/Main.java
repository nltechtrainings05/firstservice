package org.nltechtrainings.functionalinterface;

public class Main {
    static void main() {
        TestInterface testInterface = new TestInterface() {
            @Override
            public int displayInfo(int a, int b) {
                return a+b;
            }
        };
        System.out.println(testInterface.displayInfo(5,7));

        TestInterface testInterface2 = (a, b) -> a+b;
        System.out.println(testInterface2.displayInfo(5,7));
    }
}

