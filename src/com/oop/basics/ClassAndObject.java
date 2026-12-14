package com.oop.basics;

public class ClassAndObject {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.name = "Raj";
        obj.id = 101;
            obj.talk();
            obj.exam();
    }

}

class Student
{
    String name;
    int id;

    void talk()
    {

        System.out.println(name + " can Talk ");
        System.out.println(name + " can Talk and having id: "+ id);
    }

    void exam()
    {
        System.out.println(name + " having id as : "+ id + " has exam Today");
    }
}