package com.oop.concepts;

public class ParameterLessConstructor {
    public static void main(String[] args) {
        Pmlc obj = new Pmlc();
        System.out.println("Program Completed.");
    }
}
class Pmlc
{
    public Pmlc()
    {
        System.out.println("Parameter Less Constructor");
        return;
    }
}
