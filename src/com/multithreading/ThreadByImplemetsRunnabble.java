package com.multithreading;

class TestRunnable implements Runnable
{
        @Override
        public void run()
        {
            System.out.println("Child thread is running ");
        }
}
public class ThreadByImplemetsRunnabble {
    public static void main(String[] args) {
        Thread t1 = new Thread(new TestRunnable());
        t1.start();
    }
}
