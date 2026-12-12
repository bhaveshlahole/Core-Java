package com.multithreading;

class Table
{
    public synchronized void printTable(int num)
    {
        for(int i = 1; i<=10; i++)
        {
            System.out.println(num +" x "+ i + " = " + (num*i));
            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
        System.out.println("------------------------");
    }
}
public class MethodLevelSync11 {
    public static void main(String[] args) {
        Table obj = new Table();
        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                obj.printTable(5);
            }
        };
        Thread t2 = new Thread()
        {
           @Override
           public void run()
           {
               obj.printTable(10);
           }
        };

        t2.start();
        t1.start();


    }
}
