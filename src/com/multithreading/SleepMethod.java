package com.multithreading;

class ThreadSleep extends Thread
{
    @Override
    public void run()
    {
        String name = Thread.currentThread().getName();
        for(int i = 1; i<=10; i++)
        {
            System.out.println("Child Thread is Running at : "+ i + " " +  name) ;
            try
            {
               Thread.sleep(1000,2000);
               //throw new InterruptedException("Interrupted by another Thread");
            }


            catch(InterruptedException e)
            {
                System.out.println("Interrupted");
            }

        }

    }
}
public class SleepMethod {
    public static void main(String[] args) {
        System.out.println("Main Thread Started ");


        System.out.println("Main Thread Name is : " + Thread.currentThread().getName());
        ThreadSleep t1 = new ThreadSleep();
        t1.setName("Thread1");
        ThreadSleep t2 = new ThreadSleep();
        t2.setName("Thread2");

        t2.start();
        t1.start();
    }
}
