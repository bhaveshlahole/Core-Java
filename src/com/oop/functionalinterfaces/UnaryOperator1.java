package com.oop.functionalinterfaces;

import java.util.Scanner;
import java.util.function.UnaryOperator;

public class UnaryOperator1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number to square : " );
        int num = sc.nextInt();
        sc.nextLine();
        UnaryOperator<Integer> opt1 = n ->  n * n;
        System.out.println("Square of the " + num + " is : " + opt1.apply(num));
        System.out.println("Enter String to do upper Case : ");
        String st = sc.nextLine();


        UnaryOperator<String> opt2 = str -> str.toUpperCase();
        System.out.println(st + " in upper case is as : "+ opt2.apply(st));

    }
}
