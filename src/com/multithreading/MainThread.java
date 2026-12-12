package com.multithreading;

public class MainThread {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        String name = Thread.currentThread().getName();
        System.out.println("Current Thread object is : " + t);
        System.out.println("Current thread Name is : "+ t.getName());
        System.out.println("Current thread Name is by using method chaining  : "+ name);
    }
}
