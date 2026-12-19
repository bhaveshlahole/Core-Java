package com.oop.functionalinterfaces;

import java.util.Scanner;
import java.util.function.BiPredicate;
public class BiPredicate1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1 :");
        int num1 = sc.nextInt();
        System.out.println("Enter the number 2 :");
        int num2 = sc.nextInt();
        BiPredicate<Integer,Integer> b1 = (x,y) -> (x+y) % 2 == 0;
        System.out.println("The Sum of Two number are divided by two : " +b1.test(num1,num2));
    }
}
