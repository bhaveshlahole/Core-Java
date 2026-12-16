package com.oop.inheritance;

public class MethodOverriding {
    public static void main(String[] args) {
        Parrot p = new Parrot();
        p.fly();
    }
}
class Bird
{
    Bird()
    {
        super();
    }

    public void fly()
    {

        System.out.print("Bird is Flying in the sky, ");
        System.out.println("Means : You have the wings and the sky belongs to no one .");
    }
}

class Parrot extends Bird
{
    Parrot()
    {
        super();
    }
    public void fly()
    {
        System.out.println("Parrot is flying in the sky ");
        System.out.println("Means in the search of food\n");
        super.fly();
    }

}