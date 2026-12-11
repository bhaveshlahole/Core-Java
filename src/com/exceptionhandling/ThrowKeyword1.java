package com.exceptionhandling;

public class ThrowKeyword1 {
    public static void main(String[] args) {
        try
        {
            System.out.println(10/0);
           throw new ArithmeticException("Number Divided by Zero");
           //  System.out.println("hello");  =====>> Unreachable code
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }
}
