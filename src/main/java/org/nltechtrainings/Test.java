package org.nltechtrainings;

public class Test {
    private String name;
    private int age;

    public Test(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int hashCode() {
        return name.length() + (int) (Math.random()*1000000);
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Test test){
            return this.name.equals(test.name) && this.age== test.age;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Name : "+ name + " | Age: "+age;
    }
}
