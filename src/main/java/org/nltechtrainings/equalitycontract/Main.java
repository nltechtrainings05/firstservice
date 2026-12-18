package org.nltechtrainings.equalitycontract;

public class Main {
    static void main() {
        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(101, "Amit");

        System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode() == s2.hashCode());
    }
}
