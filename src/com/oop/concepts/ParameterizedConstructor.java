package com.oop.concepts;

public class ParameterizedConstructor {
    public static void main(String[] args) {
        Person obj = new Person(101,"Ravi",175,35,"S. R. Nagar");
        System.out.println(obj);
    }
}
class Person
{
    int id ;
    String name;
    int height;
    int age;
    String address;




    Person(int id, String name, int height,int age,String address)
    {
        this.id = id;
        this.name = name;
        this.height = height;
        this.age = age;
        this.address = address;
    }

    @Override
    public String toString()
    {
        return "Person [id : "+id  +",name : "+name+",Height : "+height+",age : "+age +",address : "+address + "]";
    }
}
