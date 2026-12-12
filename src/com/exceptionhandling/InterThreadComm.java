package com.exceptionhandling;


class Sync extends Thread
{
    int val = 0;
    @Override
    public void run()
    {
        synchronized(this)
        {
            System.out.println("Child Thread got the Lock");
            for(int i=1; i<=10; i++)
            {
                val = val + i;
            }

            System.out.println("Task is completed by child thread , sending the notification");
            notify();
        }
    }
}
public class InterThreadComm {
    public static void main(String[] args) {
        System.out.println("Main Thread is Started !!!!");
        Sync obj = new Sync();
        obj.start();
        synchronized(obj)
        {
            System.out.println("Main thread has Acquired the lock");
            System.out.println("Main thread is going for wait and releasing the lock ");
            try
            {
                obj.wait();
            }
            catch(InterruptedException e)
            {
               e.printStackTrace();
            }

            System.out.println("Main thread notified");
            System.out.println(obj.val);
        }
    }
}
