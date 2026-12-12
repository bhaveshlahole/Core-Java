package com.multithreading;

public class RunnableInterfaceUsingAnonymusInnerClass {
    public static void main(String[] args) {
        Runnable r = new Runnable()
        {
            @Override
            public void run()
            {
                System.out.println(Thread.currentThread().getName() + " Thread is Running ");
            }
        };
        Thread t = new Thread(r);
        t.start();
    }
}
