package com.oop.inheritance;

public class VariableHiding {
    public static void main(String[] args) {
        Developer d1 = new Developer();
        d1.show();
    }
}
class Employee
{
    protected double salary = 5000;
    public Employee()
    {
        super();
    }
}

class Developer extends Employee
{
    public Developer()
    {
        super();
    }

    public void show()
    {
        System.out.println("Salary is : "+this.salary);
    }
}
