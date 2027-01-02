package com.trickyquestion;
import java.util.Scanner;
/*
* Write a program to find number is even or odd without using % operator
* */
public class EvenOddFInd {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number to find it is even or odd :");
            int num = sc.nextInt();
            // Logic to find even or odd number without using %  operator
            if ((num & 1) == 0) {
                System.out.println("Number is Even number");
            } else {
                System.out.println("Number is odd number");
            }
        }
    }
}
