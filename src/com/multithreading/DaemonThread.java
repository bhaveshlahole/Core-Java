package com.multithreading;

public class DaemonThread {
    public static void main(String[] args) {
        System.out.println("Main Thread Started ........");
        Thread daemonThread = new Thread(()->
        {
            while(true)
            {
                System.out.println("Daemon thread is running ");
                try
                {
                  Thread.sleep(1000);
                }
                catch(InterruptedException e)
                {

                }
            }
        });
        daemonThread.setDaemon(true);
        daemonThread.start();
        Thread userThread = new Thread(()->
        {
            for(int i=1; i<=20; i++)
            {
                System.out.println("User thread is running ");
                try
                {
                    Thread.sleep(1500);
                }
                catch(InterruptedException e)
                {
                    e.printStackTrace();
                }
            }
            System.out.println("User thread completed");

        });
        userThread.start();
        System.out.println("Main Thread Ended ........");
    }
}
