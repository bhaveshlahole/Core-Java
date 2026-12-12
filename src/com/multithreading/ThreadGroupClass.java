package com.multithreading;

class Batch60  implements Runnable
{
    @Override
    public void run()
    {
        String name = Thread.currentThread().getName();
        System.out.println(name+" thread is running under Batch 60 Group");
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {

            e.printStackTrace();
        }
    }
}
public class ThreadGroupClass {
    public static void main(String[] args) {
        ThreadGroup group = new ThreadGroup("Batch_60");
        Batch60 batch = new Batch60();

        Thread t1 = new Thread(group,batch,"scott");
        Thread t2 = new Thread(group,batch,"smith");
        Thread t3 = new Thread(group,batch,"alen");
        Thread t4 = new Thread(group,batch,"jhon");

        t1.start(); t2.start(); t3.start(); t4.start();

        System.out.println("Thread Group name is : "+group.getName());
        System.out.println("Active thread under this group : "+group.activeCount());
        System.out.println(t1.toString());
    }
}
