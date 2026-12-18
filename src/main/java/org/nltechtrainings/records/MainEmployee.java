package org.nltechtrainings.records;

public class MainEmployee {
    static void main() {
        Employee employee = new Employee(101, "NLTech");
        EmployeeRecord employeeRecord = new EmployeeRecord(101, "NLTech");

        System.out.println(employee.getId());
        System.out.println(employeeRecord.id());
    }
}
