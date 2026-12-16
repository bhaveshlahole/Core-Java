package com.oop.inheritance;

public class Inheritance1 {
    public static void main(String[] args) {
        Animal a = new Tiger();
        a.eat();
        a.walk();
        //a.roar();
    }

}

class Animal
{
    public void eat()
    {
        System.out.println("Animal is Eating ");
    }
    public void walk()

    {
        System.out.println("Animal is walking ");
    }
}

class Tiger extends Animal
{
    public void eat()
    {
        System.out.println("Tiger is eating");
    }
    public void roar()

    {
        System.out.println("Tiger is Roaring ");
    }
}