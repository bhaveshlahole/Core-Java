package com.multithreading;

class ThreadPriority implements Runnable
{
    @Override
    public void run()
    {
        Thread t = Thread.currentThread();
        int count = 0;
        for(int i=1; i<=1000; i++)
        {
            count ++;
        }
        System.out.println("current Thread name is " +t.getName() + " current thread priority is : "+t.getPriority());
    }
}
public class ThreadPriorityRunnable
{
    public static void main(String[] args) {
        ThreadPriority trd = new ThreadPriority();
        Thread t1 = new Thread(trd,"First");
        Thread t2 = new Thread(trd,"Second");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

        t2.start();
        t1.start();
    }
}
