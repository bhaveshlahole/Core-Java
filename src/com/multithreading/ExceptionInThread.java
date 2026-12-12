package com.multithreading;
class TestException extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Child Thread is running ....");
        System.out.println("Current child Thread Name is : " + Thread.currentThread().getName());
    }
}
public class ExceptionInThread {
    public static void main(String[] args) {
        System.out.println("Main Thread Started ");
        System.out.println("Current Thread Name is : "+Thread.currentThread().getName());

        TestException t1 = new TestException();

        t1.start();

        TestException t2 = new TestException();
        t2.start();

        System.out.println("Exception in Main Thread : " + 10/0);
        System.out.println("Main Thread Ended.");

    }
}
