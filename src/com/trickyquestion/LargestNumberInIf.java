package com.trickyquestion;
import java.util.Scanner;
/*
* Find out Greatest of two number  using single if condition
* */
public class LargestNumberInIf {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number 1 to find out largest number : ");
            int num1 = sc.nextInt();

            System.out.println("Enter number 2 to find out largest number : ");
            int num2 = sc.nextInt();
            // Logic to find out greatest number using single if
            int result = Math.max(num2, num1);
            System.out.println("Greatest number using Math.max() : " + result);

            if(num2 > num1){
                result = num2;
            }
            System.out.println("Greatest number using if : " + result);
        }
    }
}
