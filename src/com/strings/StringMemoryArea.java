package com.strings;

public class StringMemoryArea {

    public static void main(String[] args) {
        String s1 = "java";  // String Constant pool

        s1 = s1.toUpperCase(); // heap memory

        String s2 = "java"; // String Constant pool

        System.out.println(s1);

        System.out.println(s1==s2); // false s1 is pointing to heap memory and s2 is pointing toscp

    }

}
