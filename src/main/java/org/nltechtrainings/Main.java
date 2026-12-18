package org.nltechtrainings;

import org.nltechtrainings.abstraction.CreditCardPayment;
import org.nltechtrainings.abstraction.Payment;
import org.nltechtrainings.abstraction.StudentInformation;
import org.nltechtrainings.enums.CarCategory;
import org.nltechtrainings.enums.Laptop;
import org.nltechtrainings.inheritance.Child;
import org.nltechtrainings.inheritance.Parent;

public class Main {
    public static void main() {
        System.out.println("Welcome to NLTech Trainings");
        Main main = new Main();
        System.out.println(main.sum(4, 5.0));

        String name = "NLTech";
        System.out.println(Integer.toHexString(System.identityHashCode(name)));
        name = "NLTech Trainings";
        System.out.println(Integer.toHexString(System.identityHashCode(name)));
        String name2 = "nLTech";
        System.out.println(Integer.toHexString(System.identityHashCode(name2)));

        System.out.println(name.substring(2, 5));

        StringBuffer sb = new StringBuffer("NLTech");
        System.out.println(Integer.toHexString(System.identityHashCode(sb)));
        sb.append(" Trainings");
        System.out.println(Integer.toHexString(System.identityHashCode(sb)));

        StringBuilder sb2 = new StringBuilder("NLTech");
        System.out.println(Integer.toHexString(System.identityHashCode(sb2)));
        sb2.append(" Trainings");
        System.out.println(Integer.toHexString(System.identityHashCode(sb2)));

        AdvCalculator advCalculatorObject = new AdvCalculator();
        advCalculatorObject.sub(5, 4);

        ScientificCalculator scientificCalculator = new ScientificCalculator();
        scientificCalculator.power(3, 4);

        Parent parent = new Child();
        parent.showAndAdd(5, 6);

        Test test = new Test("Lakshay", 5);
        System.out.println(test.toString());
        System.out.println(test.hashCode());
        System.out.println(test.equals(new Test("Lakshay", 5)));

        Payment payment = new CreditCardPayment();
        payment.makePayment(5.0);

        CarCategory cc = CarCategory.Hatchback;
        switch (cc) {
            case Hatchback:
                System.out.println("Hatchback");
                break;
            default:
                System.out.println("Any other category");
        }

        Laptop laptop = Laptop.Surface;
        //laptop.setPrice(40000);
        System.out.println(laptop.getPrice());

    }

    public int sum(int a, int b){
        return a+b;
    }

    public double sum(int a, double b){
        return a+b;
    }
}
