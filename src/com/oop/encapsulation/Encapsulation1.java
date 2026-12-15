package com.oop.encapsulation;

import java.util.Scanner;

public class Encapsulation1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the id :");
        int id = sc.nextInt();
       sc.nextLine();
        System.out.println("Enter the name :");
        String name = sc.nextLine();
        System.out.println("Enter the salary :");
        double sal = sc.nextDouble();
        Employee obj = new Employee(id,name,sal);
        System.out.println(obj);


        System.out.println("Enter the Salary increment :");
        double increment = sc.nextDouble();
        obj.setSal(obj.getSal()+increment);
        System.out.println(obj);
    }
}
class Employee
{
    private int id;
    private String name;
    private double salary;
    Employee(int id, String name, double salary)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary= " + salary +
                '}';
    }

    public void setId(int id)
    {
        this.id = id;
    }
    public  int getId()
    {
        return this.id;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
{
    return this.name;
}


    public  double getSal()
    {
        return this.salary;
    }

    public void setSal(double salary)
    {
        this.salary = salary;
    }

    public void incrementedSal(double increment)
    {
        if(increment <= salary)
        {
            System.out.println("Incremented Salary can no be zero");
        }

        this.salary = increment;
    }
}
