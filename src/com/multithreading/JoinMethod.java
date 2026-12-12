package com.multithreading;

class Alpha extends Thread
{
    @Override
    public void run()
    {
        String name = Thread.currentThread().getName();
        System.out.println(name + "Thread is started ");
        Beta b1 = new Beta();
        b1.setName("Beta");
        b1.start();
        try
        {
            b1.join();
        }
        catch(InterruptedException e)
        {
            System.out.println("Thread is Interrupted");
        }
        System.out.println(name + "Thread Entered From waiting to runnable ");
        for(int i = 1; i<=5;i++)
        {
            System.out.println("Thread is running at position : "+ i + " " + name);
            try
            {
                Thread.sleep(1000);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
        System.out.println("Alpha Thread is Ended");
    }
}
class Beta extends Thread
{
    @Override
    public void run()
    {
        String name = Thread.currentThread().getName();
        System.out.println(name + "Started Execution ");
        for(int i=1;i<=10;i++)
        {
            System.out.println("Thread is running at position : " +i+ " "+name);
            try
            {
                Thread.sleep(2000);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
        System.out.println("Beta Thread Ended ");
    }
}
public class JoinMethod {
    public static void main(String[] args) {
        System.out.println("Main Method Started");
        Alpha a1 = new Alpha();
        a1.setName("Alpha");

        a1.start();
        try
        {
            a1.join();
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();

        }
        System.out.println("main Method Ended ......");
    }
}
