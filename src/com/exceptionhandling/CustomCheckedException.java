package com.exceptionhandling;

import javax.xml.transform.stream.StreamSource;
import java.util.Scanner;
class InvalidAgeException extends Exception
{
    private static final long serailVersionUID = 1L;
    public InvalidAgeException()
    {

    }
    public InvalidAgeException(String errorMessage)
    {
        super(errorMessage);
    }
}
public class CustomCheckedException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (sc) {
            System.out.println("Enter your age :");
            int age = sc.nextInt();
            validateAge(age);
        } catch (InvalidAgeException e)
        {
            System.out.println(e.getMessage());
        }
    }
    public static void validateAge(int age) throws InvalidAgeException
        {
            if(age < 18)
            {
                throw new InvalidAgeException("Age is invalid ");
            }
            else
            {
                System.out.println("You are eligible for vote");
            }
        }
    }

