package com.multithreading;


class Interrupt extends Thread
{
    @Override
    public void run()
    {
        boolean isInterrupted = Thread.currentThread().isInterrupted();
        System.out.println("Is Thread Interrupted : "+ isInterrupted);
        for(int i=1; i<=5;i++)
        {
            System.out.println(i);
            try
            {
                Thread.sleep(1000);


            }
            catch(InterruptedException e)
            {
                System.out.println("Thread has Interrupted .");
                Thread.currentThread().interrupt();
            }
        }
    }
}
public class Interuptmethod {
    public static void main(String[] args) {
        Interrupt t1 = new Interrupt();
        t1.start();
        t1.interrupt();
    }
}
