package com.oop.concepts;

public class NonStaticBlock {
    public static void main(String[] args) {
        System.out.println("Main Method");
        new NSB();
        new NSB();
    }
}
class NSB
{
    {
        System.out.println("Non Static Block is Automatically Executed Each time When object is created .");
    }
}
