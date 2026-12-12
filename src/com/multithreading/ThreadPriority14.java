package com.multithreading;

public class ThreadPriority14 {
    public static void main(String[] args) {
        Thread t1 = new Thread();
        System.out.println("Main thread Priority is : "+ t1.getPriority());
        t1.setPriority(10);
        System.out.println("Now the Thread Priority is : " + t1.getPriority());
    }
}
