package com.multithreading;
class StaticSync
{
    public static synchronized void printTable(int num)
    {
        String name = Thread.currentThread().getName();
        System.out.println("Running Thread name is : "+name);
        for(int i=1; i<=10; i++)
        {
            System.out.println(num + " x " + i + " = " + (num*1));
            try
            {
                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            {

                System.out.println("Thread Is Interrupted ");
            }
        }
    }
}
public class StaticSync13 {
    public static void main(String[] args) {

        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                StaticSync.printTable(5);
            }
        };

        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                StaticSync.printTable(10);
            }
        };

        Runnable r1 = () -> StaticSync.printTable(15);
        Thread t3 = new Thread(r1);

        t1.start();
        t2.start();
        t3.start();

    }
}
