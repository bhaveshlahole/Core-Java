package com.oop.concepts;

public class ConstructorChaining {
    public static void main(String[] args) {
        Emp emp = new Emp(101);
    }
}
class Emp
{
    Emp(int id)
    {
        this(101,"Ravi");
        System.out.println("Id is : "+id + " -----------Constructor 1");
        System.out.println();
    }
    Emp(int id , String name)
    {

        this(id,name,56234.5);
        System.out.println("Id : "+ id +"Name : "+name + " ------------Constructor 2");
        System.out.println();
    }

    Emp(int id, String name,double salary)
    {
        this(id,name,salary,"Ameerpet");
        System.out.println("Id : "+ id +"Name : "+name + "Salary : "+salary  + " -----------Constructor 3");
        System.out.println();
    }
    Emp (int id,String name , double salary, String address)
    {
        System.out.println("--------------Constructor 4");
        System.out.println("Id : "+id);
        System.out.println("Name : "+name);
        System.out.println("Salary : "+salary);
        System.out.println("Address : "+address);
        System.out.println();
    }
}
