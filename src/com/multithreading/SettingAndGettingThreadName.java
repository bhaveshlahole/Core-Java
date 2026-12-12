package com.multithreading;

class SetAndGetThreadName extends Thread
{
    @Override
    public void run()
    {
        String name = Thread.currentThread().getName();
        System.out.println("Chidld Thread Name is : "+ name);
    }
}
public class SettingAndGettingThreadName {
    public static void main(String[] args) {
        System.out.println("Main thread Started : " + Thread.currentThread().getName());
        SetAndGetThreadName t1 = new SetAndGetThreadName();
        t1.setName("child1");

        SetAndGetThreadName t2 = new SetAndGetThreadName();
        t2.setName("Child2");
        t1.start(); t2.start();

        System.out.println("Main Thread Ended ......");
    }
}
