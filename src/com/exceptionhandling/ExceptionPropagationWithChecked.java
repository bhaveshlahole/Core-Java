package com.exceptionhandling;

class foo
{
    static
    {
        System.out.println("Inside the foo method");
    }
}
public class ExceptionPropagationWithChecked {
    public static void main(String[] args) {
        System.out.println("Main method started !!");
        m1();
        System.out.println("Main Method Ended");
    }


    public static void m1() {
        System.out.println("m1() method started ");
        try {
            m2();
        } catch (ClassNotFoundException e) {
            System.out.println("Handled by m1 method");
        }
        System.out.println("m1() method ended");
    }

    public static void m2() throws ClassNotFoundException
    {
        System.out.println("m2() method started");
        Class.forName("com.exceptionhandling.foo");
        System.out.println("m2() method ended");
    }
}
