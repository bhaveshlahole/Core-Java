package com.oop.concepts;

public class NSB2 {
    public static void main(String[] args) {
        new Sample();
        System.out.println("-----------------------------------------");
        new Sample();
    }
}
class Sample
{
    Sample()
    {
        super();
        System.out.println("No argument Constructor ");
    }
    {
        System.out.println("Non static block always executed when object is created");
    }
}