package com.trickyquestion;
/*
* Method overloading of main method
* */
public class MainMethodOverloading {
    public static void main(String[] args) {
        System.out.println("Normal Main method with String as parameter : ");
        main(10);
    }
    // Another main method
    public static void main(int x)
    {
        System.out.println("Overloaded main method using int as parameter : ");
        System.out.println("value is "+x);
    }
}
