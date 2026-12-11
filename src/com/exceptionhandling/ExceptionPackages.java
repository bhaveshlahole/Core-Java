package com.exceptionhandling;

public class ExceptionPackages {
    public static void main(String[] args) {
        Exception e1 = new ArithmeticException();
        System.out.println("\nException package :"+e1);

        Exception e2 = new ArithmeticException("Number Divided by Zero error");
        System.out.println(e2);
        Exception e3 = new NullPointerException("Reference is pointing to null");
        System.out.println(e3);
    }
}
