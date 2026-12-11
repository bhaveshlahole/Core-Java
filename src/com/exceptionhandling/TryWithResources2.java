package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryWithResources2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try(sc)
        {
            System.out.println("Enter salary");
            double sal = sc.nextDouble();

            System.out.println("salary is : " + sal);
        }
        catch(InputMismatchException e)
        {

            System.out.println("Salary is not in Proper formart");
        }
    }
}
