package com.multithreading;

class BlockLevel
{
    public void printThreadName() {
        String name = Thread.currentThread().getName();
        System.out.println("Running Thread Name is : " + name);

        synchronized (this) {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Running thread name is : " + name + " at " + i);
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    System.out.println("Thread Interrupted");
                }
            }
        }
    }
}
public class BlockSync12 {
    public static void main(String[] args) {
        BlockLevel obj = new BlockLevel();
        Runnable r1 = () -> obj.printThreadName();
        Thread t1 = new Thread(r1,"Child1");
        Thread t2 = new Thread(r1,"Child2");
        t1.start();
        t2.start();

    }
}
