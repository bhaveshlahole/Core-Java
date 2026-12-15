package com.oop.concepts;

public class CopyConstructor {
    public static void main(String[] args) {
        Products p1 = new Products(153126,"Laptop",85066);
        Products p2 = new Products(p1);
        System.out.println("Object 1 : "+ p1);
        System.out.println("Object 2 : "+ p2);
    }
}

class Products
{
    int id;
    String name;
    double salary;

    Products(int id, String name,double salary)
    {
        this.id = id;

        this.name = name;
        this.salary = salary;
    }

    Products(Products p1)
    {
        this.id = p1.id;
        this.name = p1.name;
        this.salary = p1.salary;
    }

    @Override
    public String toString() {
        return "Products[" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ']';
    }
}
