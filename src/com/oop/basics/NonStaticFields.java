package com.oop.basics;

import java.util.Scanner;

public class NonStaticFields {
    public static void main(String[] args) {
        EmployeeDetail obj = new EmployeeDetail();
        Scanner sc = new Scanner(System.in);
        System.out.println( "Entre the id ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println( "Enter Your Name :  ");
        String name = sc.nextLine();

        System.out.println( "Enter Salary :");
        double sal = sc.nextDouble();

        obj.setEmpDetail(id,name,sal);
        obj.setEmpGrade();
        System.out.println(obj.getEmpData());

    }
}

class EmployeeDetail
{
    int empId;
    String empName ;
    double empSalary;
    char empGrade;



    void setEmpDetail(int id, String name,double sal)
    {
        empId = id;
        empName = name;
        empSalary = sal;
    }

    public void setEmpGrade()
    {
        if(empSalary >= 10000)
        {
            empGrade = 'A';
        }
        else if (empSalary >= 75000)
        {
            empGrade = 'B';
        }
        else if(empSalary >= 50000)
        {
            empGrade = 'C';
        }
        else
        {
            empGrade = 'D';
        }

    }

    String getEmpData()
    {
        return "[Employee id :" +empId +", Employee Name : " + empName + ", Employee Salary :"+ empSalary + ",Employee Grade "+empGrade + "].";
    }
}