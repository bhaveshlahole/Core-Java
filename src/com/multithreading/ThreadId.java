package com.multithreading;

class ThreadIdFind extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Child Thread");
    }
}
public class ThreadId {
    public static void main(String[] args) {
        ThreadIdFind t1 = new ThreadIdFind();
        System.out.println("Thread Id is as : "+ t1.threadId());
    }
}
