package com.oop.basics;

public class StaticFieldCopy {
    public static void main(String[] args) {
        DemoStatic obj1 = new DemoStatic();
        DemoStatic obj2 = new DemoStatic();
        System.out.println("Value of Static Filed/ Variable Changes due to single copy");
        ++obj1.x;
        ++obj2.x;
        obj1.show(); obj2.show();
    }
}
class DemoStatic
{
    static int x = 100;

    public void show()
    {
        System.out.println("Value of X is : "+x);
    }
}
