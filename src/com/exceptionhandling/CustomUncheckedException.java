package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

class GreaterMarksException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    public GreaterMarksException()
    {

    }
    public GreaterMarksException(String errorMessage)
    {
        super(errorMessage);
    }
}
public class CustomUncheckedException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try(sc)
        {
            System.out.println("Enter the marks :");
            int marks = sc.nextInt();
            validateMarks(marks);
        }
        catch(GreaterMarksException e)
        {
            System.out.println(e);
        }
        catch(InputMismatchException e)
        {
            System.out.println("Input is not in proper format");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void validateMarks(int marks)
    {
        if(marks > 100)
        {
            throw new GreaterMarksException("Marks are greater than 100 ");
        }
        else
        {
            System.out.println("Yours Marks are : " + marks);
        }
    }
}
