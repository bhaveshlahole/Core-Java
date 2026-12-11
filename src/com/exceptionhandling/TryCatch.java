package com.exceptionhandling;

import java.sql.SQLOutput;
import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try
        {
            System.out.println("Enter the Value for num1");
            int num1 = sc.nextInt();
            System.out.println("Enter the Value for num2");
            int num2 = sc.nextInt();
            int c = num1/num2;
            System.out.println("Result " + c);

            System.out.println("End of try block");
        }
        catch(Exception e)

        {
            System.out.println("Inside Catch Block");
            System.err.println(e);
        }

        finally
        {

            sc.close();
        }
        System.out.println("Main Method Ended");



    }

}
