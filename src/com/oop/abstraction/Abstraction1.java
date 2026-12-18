package com.oop.abstraction;

import java.awt.*;

public class Abstraction1 {
    public static void main(String[] args) {
        Shapes s = null;
        s = new Rectangle();  s.draw();
        s = new Circle();  s.draw();

    }
}

 abstract class Shapes
{
     public abstract void draw();


}

class Rectangle extends Shapes
{
    @Override
    public void draw()
    {
        System.out.println("Rectangle is drawing");
    }
}


class Circle extends Shapes
{
     @Override
    public void draw()
    {
        System.out.println("Circle is drawing");
    }
}