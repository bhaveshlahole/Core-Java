package com.oop.functionalinterfaces;

import java.util.function.BiConsumer;
record Employee(int id,String name, double salary)
{}
public class BIConsumer1 {
    public static void main(String[] args) {
        BiConsumer<Employee,Double> b1 = (employee,bonus) ->
        {
          double incrementedSalary = employee.salary() + bonus;
            System.out.println("Salary with increment is : "+incrementedSalary);
        };
        Employee e1 = new Employee(101,"scott",5000);
        System.out.println(e1);
        b1.accept(e1,50000D);
    }
}
