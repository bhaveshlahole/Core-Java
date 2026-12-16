package com.oop.concepts;

public class DownCasting {
    public static void main(String[] args) {
        Xuv x = new Suv();
        Suv s = (Suv) x;
        s.run();

    }
}
class Xuv
{
    public void run()
    {
        System.out.println("Xuv is running on road");
    }
    public void race()


    {

        System.out.println("Xuv Car participated in the race");
    }
}
class Suv extends Xuv
{

    public void run()
    {
        System.out.println("Suv car is running on the road");
    }
}