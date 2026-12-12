package com.multithreading;

public class RunnableWithoutReference10 {
    public static void main(String[] args) {
        Thread t = new Thread(new Runnable()
        {
            @Override
            public void run()
            {
                System.out.println("Thread name is "+Thread.currentThread().getName());
            }
        });
        t.start();
    }
}
