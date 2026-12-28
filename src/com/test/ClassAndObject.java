package com.test;
/*
* Write a Program on Classes and Object
* */
class Demo
{
    int id;
    String name;

    // Demo Class Constructor
    Demo(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
}


public class ClassAndObject {
    public static void main(String[] args) {

        Demo obj = new Demo(1001,"Ravi");

        // Calling id and Name through object
        System.out.println("Id is : "+obj.id);
        System.out.println("Name is : "+obj.name);
    }
}
