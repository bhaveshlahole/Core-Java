package com.oop.basics;

public class NonStaticFieldCopy {
    public static void main(String[] args) {
        Demo d1 = new Demo();
        Demo d2 = new Demo();
        ++d1.x;
        --d2.x;
        d1.show();
        d2.show();
        System.out.println("Instance / Non Static variable creates copy of Itself");
    }
}
class Demo
{
    int x = 100;
    void show()
    {
        System.out.println("Value of X is : "+ x);
    }
}