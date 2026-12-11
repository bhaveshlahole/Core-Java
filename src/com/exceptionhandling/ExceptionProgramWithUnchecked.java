package com.exceptionhandling;

public class ExceptionProgramWithUnchecked {
    public static void m1()
    {
        System.out.println("m1() Method Started ");
        m2();
        System.out.println("m1() method ended");
    }
    public static void m2()
    {
        System.out.println("m2() method Started");
        System.out.println(10/0);
        System.out.println("m2() method ended ");
    }
    public static void main(String[] args) {
        System.out.println("Main Method Started");
        try
        {
             m1();
        }
        catch(Exception e)
        {
            System.out.println(e.toString());
        }
        System.out.println("Main Method Ended !");

    }
}
