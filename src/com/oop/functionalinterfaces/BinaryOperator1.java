package com.oop.functionalinterfaces;
import java.util.Scanner;
import java.util.function.BinaryOperator;

public class BinaryOperator1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Double value to add : ");
        double d1 = sc.nextDouble();

        System.out.println("Enter Double value to add : ");
        double d2 = sc.nextDouble();

        BinaryOperator<Double> addAmount = (amt1 , amt2) -> (amt1 + amt2);
        Double total = addAmount.apply(d1,d2);

        System.out.println("The Total sum is : "+ total);



    }
}
