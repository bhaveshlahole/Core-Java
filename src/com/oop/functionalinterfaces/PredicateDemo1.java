package com.oop.functionalinterfaces;
import java.util.function.Predicate;
import java.util.Scanner;

public class PredicateDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Predicate<Integer> p1 = age -> age > 18;
        System.out.println("Enter the persons Age :");
        int userAge  = sc.nextInt();
        System.out.println("Are you eligible for vote : "+ p1.test(userAge));
    }
}
