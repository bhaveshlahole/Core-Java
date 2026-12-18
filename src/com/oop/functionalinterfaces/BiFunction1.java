package com.oop.functionalinterfaces;

import java.util.function.BiFunction;

record Employee1(Integer id, String name , Double salary)
{

}
public class BiFunction1 {
    public static void main(String[] args) {
        BiFunction<Employee1,Double,Double> fn1 = (employee,bonus) ->
        {
            double updatedSalary = employee.salary() + bonus;
            return updatedSalary;
        };



        Employee1 emp = new Employee1(1001,"Smith",750000D);
        double bonus = 10000;
        getTotalAmount(fn1,emp,bonus);

    }
    public static void getTotalAmount(BiFunction<Employee1,Double,Double> fn,Employee1 e, double amt)
    {
        Double updatedDalary = fn.apply(e,amt);
        System.out.println("Employee Detail : "+e);
        System.out.println("Total Salary with bonus is : "+updatedDalary);
    }
}
