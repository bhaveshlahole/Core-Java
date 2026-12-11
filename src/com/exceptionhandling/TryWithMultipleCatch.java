package com.exceptionhandling;

public class TryWithMultipleCatch {
    public static void main(String[] args) {
        try
        {
           int z = 10/0;
            System.out.println(z);

            int [] arr = {10,20,30,40,50};
            System.out.println(arr[5]);
        }

        catch(ArithmeticException e)
        {
            System.err.println("Number Divide by zero ");
        }

        catch(ArrayIndexOutOfBoundsException e)
        {
            System.err.println("Array index out of bound ");
        }
        catch(Exception e)
        {
            System.err.println("Probably Some other Problem");
        }
    }
}
