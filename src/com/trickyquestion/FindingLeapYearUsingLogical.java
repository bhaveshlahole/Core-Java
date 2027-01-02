package com.trickyquestion;
import java.util.Scanner;
/*
* Write a Java Program to find out the year is leap year or not using if else and logical operator
* */
public class FindingLeapYearUsingLogical {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a year to check it is leap year or not : ");
            int year = sc.nextInt();
            // Logic to find out the year is leap year or not
            if ((year % 400 == 0 && year % 100 != 0) || year % 4 == 0) {
                System.out.println("Entered year is leap year : " + year);
            } else {
                System.out.println("Entered year is not leap year : " + year);
            }
        }
    }
}
