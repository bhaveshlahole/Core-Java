package com.oop.basics;

public class Constructor {
    public static void main(String[] args) {
        Employee obj = new Employee("Ravi",101,5216.6);
        obj.showEmpDetails();
    }
}
class Employee
{
    String employeeName;
    int employeeId;
    double employeeSalary;
    Employee(String name,int id, double salary)
    {
        employeeId = id;
        employeeName = name;

        employeeSalary=salary;
    }

    public void showEmpDetails()
    {
        System.out.println("ID of the employee is : "+ employeeId);
        System.out.println("Name of  the employee is : "+ employeeName);
        System.out.println("salary of the employee is : "+ employeeSalary);
    }

}