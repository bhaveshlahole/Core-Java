package com.multithreading;

class Test extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Child Thread is Running");
        System.out.println("Child Thread is Running in Separate Memory Stack ");
    }


}
public class isAliveMethod {
    public static void main(String[] args) {
        System.out.println("Main thread is Started");


        Test t1 = new Test();
        System.out.println("Checking isAlive method before child thread start : " + t1.isAlive());
        t1.start();
        System.out.println("Checking isAlive method After child thread start : " + t1.isAlive());
        System.out.println("Main Method Ended");
    }
}
