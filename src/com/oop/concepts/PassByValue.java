package com.oop.concepts;

public class PassByValue {
    public static void main(String[] args) {
        int x = 10;
        accept(x);
        System.out.println("Variable : " + x);

    }
    static void accept(int y) {
        System.out.println("After Just Passing :" + y);
        y = y + 20;
        System.out.println("After Addition :" + y);
    }
}
