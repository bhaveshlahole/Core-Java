package com.oop.functionalinterfaces;

import java.util.function.Supplier;

public class Supplier1 {
    public static void main(String[] args) {
        Supplier<String> s1 = ()-> 12+245+"Java"+20+26;
        System.out.println("The String is as : " + s1.get());
    }
}
