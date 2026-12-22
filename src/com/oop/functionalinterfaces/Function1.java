package com.oop.functionalinterfaces;

import java.util.Scanner;
import java.util.function.Function;

public class Function1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String to calculate Length");
        String name = sc.nextLine();

        Function<String ,Integer> fn1 = str -> str.length();
        System.out.println("Length of the String "+name + " is : "+ fn1.apply(name));
    }
}
