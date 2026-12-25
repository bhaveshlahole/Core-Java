package com.collections.set.hashset;
import java.util.*;
public class StringBuffer {
    public StringBuffer(String html) {
    }

    public static void main(String[] args) {
        // String Values initialization here
        String s1 = "Java";
        String s2 = "Java";
        System.out.println("Comparing with eqials() : "+ s1.equals(s2)); // equals method
        System.out.println("Comparing with hsahCode() : "+ s1.hashCode() +" : "+s2.hashCode()); // hashCode comparison

        // String Buffer initialization
        StringBuffer sb1 = new StringBuffer("Html");
        StringBuffer sb2 = new StringBuffer("Html");


        System.out.println(sb1.equals(sb2));           // Buffer equals method
        System.out.println(sb1.hashCode() +" : " +sb2.hashCode());  // hashCode of buffer method


        Set<String> setString = new HashSet<>();
        setString.add(new String("Java"));
        setString.add(new String("Java"));
        System.out.println("Size of String is : "+setString.size());

        System.out.println("-------------------------------");
        Set<StringBuffer> setBuffer = new HashSet<>();
        setBuffer.add(new StringBuffer("Java"));
        setBuffer.add(new StringBuffer("Java"));
        System.out.println("Size of the StringBuffer is : "+setBuffer.size());

    }
}
