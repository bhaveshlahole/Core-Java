package com.oop.concepts;

public class ShallowCopy {
    public static void main(String[] args) {
        Student obj1 = new Student(101,"Ravi");
        System.out.println("Object 1 : "+obj1);

        Student obj2 = obj1;
        obj2.setName("Kishan");
        obj2.setId(102);
        System.out.println("Object 2 : "+obj2);
        System.out.println("object 1 after edited by object 2 : "+ obj1);
    }
}
class Student
{
    int id;
    String name;

    Student(int id,String name)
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
        return this.id;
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
        return "Student[" +
                "id=" + id +
                ", name='" + name + '\'' +
                ']';
    }


}