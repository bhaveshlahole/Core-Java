package com.multithreading;
class TestYiled implements Runnable
{
    @Override
    public  void run()
    {
        String name = Thread.currentThread().getName();
        for(int i=1; i<=10;i++)
        {
            System.out.println(i + " by " + name + " thread");
            if(name.equals("Child 1"))
            {
                Thread.yield();
            }
        }
    }
}
public class YieldMethod {
    public static void main(String[] args) {
        TestYiled obj = new TestYiled();
        Thread t1 = new Thread(obj,"Child 1");
        Thread t2 = new Thread(obj,"Child 2");

        t1.start();
        t2.start();
    }
}
