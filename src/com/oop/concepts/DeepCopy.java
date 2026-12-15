package com.oop.concepts;

public class DeepCopy {
    public static void main(String[] args) {
        Employee obj1 = new Employee();
        Employee obj2 = new Employee(101,"ravi");
        System.out.println("Before Process : ");
        System.out.println(obj1 + " : " + obj2);

        obj1.setId(obj2.getId());
        obj1.setName(obj2.getName());
        System.out.println("After Copying obj2 data into obj1");
        System.out.println(obj1 + " : " + obj2);
        obj2.setId(102);
        obj2.setName("Kishan");


        System.out.println("After Changing obj 2 data");
        System.out.println(obj1 + " : " + obj2);

    }
}
class Employee
{
    int id;
    String name;

    public Employee()
    {
        id = 0;
        name = null;
    }
    public Employee(int id, String name)
    {
        this.id = id;
        this.name = name;

    }

    public void setId(int id)
    {
        this.id = id;
    }
    public int getId()
    {
        return id;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    @Override
    public String toString() {
        return "Employee[" +
                "id=" + id +
                ", name='" + name + '\'' +
                ']';
    }
}