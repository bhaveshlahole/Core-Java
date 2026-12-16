package com.oop.inheritance;

public class HierarchicalInheritance {
    public static void main(String[] args) {
        Hosteller hstl = new Hosteller(101,"Ravi",12530,5000);
        System.out.println(hstl);
        DaySchooler dysch = new DaySchooler(101,"ravi",35260,5000);
        System.out.println(dysch);

    }
}
class Student
{
    protected int id;
    protected String name;
    protected double examFees;
    Student(int id, String name, double examFees)
    {
            super();
        this.id = id;
        this.name = name;
        this.examFees = examFees;
    }
}

class Hosteller extends Student
{
    protected double hostelfees;
    Hosteller(int id, String name,double examFess , double hostelfees)
    {
        super(id,name,examFess);
        this.hostelfees = hostelfees;
    }

    @Override
    public String toString() {
        return "Hosteller[" +
                "id=" + id +
                ", examFees=" + examFees +
                ", name='" + name + '\'' +
                ", hostelfees=" + hostelfees +
                ']';
    }
}

class DaySchooler extends Student
{
    protected double transportFees;
    DaySchooler(int id, String name, double examFees,double transportFees)
    {
        super(id,name,examFees);
        this.transportFees = transportFees;
    }

    @Override
    public String toString() {
        return "DaySchooler[" +
                "transportFees=" + transportFees +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", examFees=" + examFees +
                ']';
    }
}