package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatchFinally {
    public static void main(String[] args) {
        Scanner sc = null;
        try
        {
          sc = new Scanner(System.in);
            System.out.println("Enter your age :");
            int age = sc.nextInt();
            System.out.println("Your age is : " + age);
        }
        catch(InputMismatchException e)
        {
            System.out.println("Inside Catch Block here ");
            System.err.println("Input is not in proper format ");
        }
        finally
        {
            System.out.println("Inside the finally block ");
            sc.close();
        }
        System.out.println("Execution Completed");





    }
}
